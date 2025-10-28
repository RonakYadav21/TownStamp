package com.townstamp.service;

import com.townstamp.entity.TrustedPeople;
import com.townstamp.repository.TrustedPeopleRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.entity.Signup;
import com.townstamp.util.LoggedInUserUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public List<TrustedPeople> getTrustedPeopleByUserId(Long userId) {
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
}
