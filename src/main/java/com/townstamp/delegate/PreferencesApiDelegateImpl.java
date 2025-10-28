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
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<UnifiedApiResponse> getUserPreferences(String xTenantID, Integer userId) {

        if (xTenantID == null || xTenantID.isEmpty()) {
            return buildErrorResponse("Missing tenant ID", HttpStatus.BAD_REQUEST);
        }

        Optional<Signup> userOpt = signupRepository.findById(userId.longValue());
        if (userOpt.isEmpty()) {
            return buildErrorResponse("User not found", HttpStatus.NOT_FOUND);
        }

        Optional<UserPreference> prefOpt = userPreferenceRepository.findByUserId(userId.longValue());
        if (prefOpt.isEmpty()) {
            return buildErrorResponse("Preferences not found", HttpStatus.NOT_FOUND);
        }

        UserPreference preference = prefOpt.get();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new UnifiedApiResponse()
                        .meta(new ErrorResponse()
                                .error(null)
                                .httpResponse(HttpStatus.OK.name())
                                .responseCode(HttpStatus.OK.value()))
                        .data(preference));
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<UnifiedApiResponse> saveUserPreferences(String xTenantID,
                                                                  Integer userId,
                                                                  UserPreferenceDTO userPreferenceDTO) {
        if (xTenantID == null || xTenantID.isEmpty()) {
            return buildErrorResponse("Missing tenant ID", HttpStatus.BAD_REQUEST);
        }

        Optional<Signup> userOpt = signupRepository.findById(userId.longValue());
        if (userOpt.isEmpty()) {
            return buildErrorResponse("User not found", HttpStatus.NOT_FOUND);
        }

        Signup user = userOpt.get();

        UserPreference pref = userPreferenceRepository.findByUserId(user.getId())
                .orElseGet(() -> {
                    UserPreference newPref = new UserPreference();
                    newPref.setUser(user);
                    return newPref;
                });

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
            UserPreference savedPref = userPreferenceRepository.save(pref);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new UnifiedApiResponse()
                            .meta(new ErrorResponse()
                                    .error(null)
                                    .httpResponse(HttpStatus.CREATED.name())
                                    .responseCode(HttpStatus.CREATED.value()))
                            .data(savedPref));

        } catch (Exception e) {
            e.printStackTrace();
            return buildErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 🔹 Helper method for uniform error responses
    private ResponseEntity<UnifiedApiResponse> buildErrorResponse(String message, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(new UnifiedApiResponse()
                        .meta(new ErrorResponse()
                                .error(message)
                                .httpResponse(status.name())
                                .responseCode(status.value()))
                        .data(null));
    }
}
