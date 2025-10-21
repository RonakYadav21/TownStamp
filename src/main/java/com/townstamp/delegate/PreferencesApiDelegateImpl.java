package com.townstamp.delegate;

import com.townstamp.APIs.userPreference.PreferencesApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entity.UserPreference;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UserPreferenceDTO;
import com.townstamp.repository.UserPreferenceRepository;
import com.townstamp.repository.signupRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PreferencesApiDelegateImpl implements PreferencesApiDelegate {

    private final UserPreferenceRepository userPreferenceRepository;
    private final signupRepository signupRepository;

    @Override
    @Transactional(readOnly = true)
    public ResponseEntity<UnifiedApiResponse> getUserPreferences(String xTenantID, Integer userId) {
        if (xTenantID == null || xTenantID.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error("Missing tenant ID")
                                    .httpResponse("BAD_REQUEST")
                                    .responseCode(400))
                            .data(null));
        }

        Optional<Signup> userOpt = signupRepository.findById(userId.longValue());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error("User not found")
                                    .httpResponse("NOT_FOUND")
                                    .responseCode(404))
                            .data(null));
        }

        Optional<UserPreference> prefOpt = userPreferenceRepository.findByUserId(userId.longValue());
        if (prefOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error("Preferences not found")
                                    .httpResponse("NOT_FOUND")
                                    .responseCode(404))
                            .data(null));
        }

        return ResponseEntity.ok(new UnifiedApiResponse()
                .meta(null)
                .data(prefOpt.get()));
    }

    @Override
    @Transactional
    public ResponseEntity<UnifiedApiResponse> saveUserPreferences(String xTenantID,
                                                                  Integer userId,
                                                                  UserPreferenceDTO userPreferenceDTO) {
        if (xTenantID == null || xTenantID.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error("Missing tenant ID")
                                    .httpResponse("BAD_REQUEST")
                                    .responseCode(400))
                            .data(null));
        }

        Optional<Signup> userOpt = signupRepository.findById(userId.longValue());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error("User not found")
                                    .httpResponse("NOT_FOUND")
                                    .responseCode(404))
                            .data(null));
        }

        Signup user = userOpt.get();

        // Check if preference already exists
        UserPreference pref = userPreferenceRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    UserPreference newPref = new UserPreference();
                    newPref.setUser(user);
                    return newPref;
                });

        // Map DTO -> Entity safely
        pref.setMinAge(userPreferenceDTO.getMinAge());
        pref.setMaxAge(userPreferenceDTO.getMaxAge());
        pref.setMinDistanceKm(userPreferenceDTO.getMinDistanceKm());
        pref.setMaxDistanceKm(userPreferenceDTO.getMaxDistanceKm());
        pref.setInterestMatchPriority(
                userPreferenceDTO.getInterestMatchPriority() != null
                        ? userPreferenceDTO.getInterestMatchPriority()
                        : false
        );
        pref.setPreferredVenues(
                userPreferenceDTO.getPreferredVenues() != null
                        ? userPreferenceDTO.getPreferredVenues()
                        : new ArrayList<>()
        );

        try {
            // Save to DB
            UserPreference savedPref = userPreferenceRepository.save(pref);

            return ResponseEntity.ok(new UnifiedApiResponse()
                    .meta(null)
                    .data(savedPref));

        } catch (Exception e) {
            // Log and rethrow to avoid UnexpectedRollbackException
            e.printStackTrace();
            throw e;
        }
    }
}
