package com.townstamp.service;

import com.townstamp.entity.TrustedPeople;
import com.townstamp.entityDTO.PanicRequestDTO;
import com.townstamp.entityDTO.PanicResponseDTO;
import com.townstamp.repository.TrustedPeopleRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.entity.Signup;
import com.townstamp.util.LoggedInUserUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrustedPeopleService {

    private final TrustedPeopleRepository trustedPeopleRepository;
    private final signupRepository signupRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    public TrustedPeopleService(TrustedPeopleRepository trustedPeopleRepository,
                                signupRepository signupRepository,
                                LoggedInUserUtil loggedInUserUtil) {
        this.trustedPeopleRepository = trustedPeopleRepository;
        this.signupRepository = signupRepository;
        this.loggedInUserUtil = loggedInUserUtil;
    }

    // ✅ Create new trusted person
    public TrustedPeople createTrustedPerson(TrustedPeople trustedPerson) {
        Long userId = loggedInUserUtil.getCurrentUser().getId();
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        trustedPerson.setUser(user);
        return trustedPeopleRepository.save(trustedPerson);
    }

    // ✅ Get all trusted people (admin-level or debugging use)
    public List<TrustedPeople> getAllTrustedPeople() {
        return trustedPeopleRepository.findAll();
    }

    // ✅ Get trusted people by logged-in user ID or provided ID
    public List<TrustedPeople> getTrustedPeopleByUserId() {
        Long userId = loggedInUserUtil.getCurrentUser().getId();
        return trustedPeopleRepository.findByUserId(userId);
    }

    // ✅ Get trusted person by ID
    public Optional<TrustedPeople> getTrustedPersonById(Long id) {
        return trustedPeopleRepository.findById(id);
    }

    // ✅ Update trusted person by ID
    public TrustedPeople updateTrustedPerson(Long id, TrustedPeople updatedPerson) {
        return trustedPeopleRepository.findById(id)
                .map(existing -> {
                    if (updatedPerson.getName() != null)
                        existing.setName(updatedPerson.getName());
                    if (updatedPerson.getPhone() != null)
                        existing.setPhone(updatedPerson.getPhone());
                    if (updatedPerson.getEmail() != null)
                        existing.setEmail(updatedPerson.getEmail());
                    if (updatedPerson.getGender() != null)
                        existing.setGender(updatedPerson.getGender());
                    if (updatedPerson.getRelation() != null)
                        existing.setRelation(updatedPerson.getRelation());
                    return trustedPeopleRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Trusted person not found with id: " + id));
    }

    // ✅ Delete trusted person by ID
    public void deleteTrustedPerson(Long id) {
        if (!trustedPeopleRepository.existsById(id)) {
            throw new RuntimeException("Trusted person not found with id: " + id);
        }
        trustedPeopleRepository.deleteById(id);
    }

    public PanicResponseDTO sendPanicAlert(PanicRequestDTO dto) {
        Long userId = loggedInUserUtil.getCurrentUser().getId();

        List<TrustedPeople> contacts = trustedPeopleRepository.findByUserId(userId);
        if (contacts.isEmpty()) {
            throw new RuntimeException("No trusted contacts found for user ID: " + userId);
        }

        List<String> phoneNumbers = contacts.stream()
                .map(TrustedPeople::getPhone)
                .collect(Collectors.toList());

        String message = "🚨 Emergency Alert! User might be in danger.\n" +
                "Location: " + dto.getLatitude() + ", " + dto.getLongitude();

        // Abhi ke liye console pe print kar rahe hain (Twilio add kar sakte hain)
        phoneNumbers.forEach(phone ->
                System.out.println("Sending SMS to " + phone + ": " + message)
        );

        PanicResponseDTO response = new PanicResponseDTO();
        response.setMessage("Panic alert sent successfully to " + phoneNumbers.size() + " contacts.");
        response.setNotifiedContacts(phoneNumbers);
        response.setLatitude(dto.getLatitude());
        response.setLongitude(dto.getLongitude());
        response.setTimestamp(LocalDateTime.now());

        return response;
    }
}
