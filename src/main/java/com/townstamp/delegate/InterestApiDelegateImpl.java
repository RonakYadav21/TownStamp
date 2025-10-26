package com.townstamp.delegate;

import com.townstamp.APIs.UserInterest.InterestsApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.InterestDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.enums.Adventure_Travel;
import com.townstamp.enums.Lifestyle_Personality;
import com.townstamp.enums.Sports_Fitness;
import com.townstamp.service.InterestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class InterestApiDelegateImpl implements InterestsApiDelegate {


    @Autowired
    private InterestService interestService;

    // ---------------- Utility Methods ----------------
    private ErrorResponse buildMeta(String message, HttpStatus status) {
        ErrorResponse meta = new ErrorResponse();
        meta.setError(message);
        meta.setResponseCode(status.value());
        meta.setHttpResponse(status.name());
        return meta;
    }

    private ResponseEntity<UnifiedApiResponse> buildResponse(Object data, HttpStatus status, String message) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(buildMeta(message, status));
        response.setData(data);
        return ResponseEntity.status(status).body(response);
    }

    // ---------------- CREATE Interest ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsPost(String xTenantID, Long userId, InterestDTO interestDTO) {
        InterestDTO created = interestService.createInterest(userId, interestDTO);

        if (created == null) {
            return buildResponse(null, HttpStatus.BAD_REQUEST, "UserId not found in signup table");
        }

        return buildResponse(created, HttpStatus.CREATED, "Interest created successfully");
    }

    // ---------------- GET Interest by userId ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsIdGet(String xTenantID, Long userId) {
        InterestDTO dto = interestService.getInterest(userId).orElse(null);

        if (dto == null) {
            return buildResponse(null, HttpStatus.NOT_FOUND, "Interest not found");
        }

        return buildResponse(dto, HttpStatus.OK, "Interest retrieved successfully");
    }

    // ---------------- UPDATE Interest ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsIdPut(String xTenantID, Long userId, InterestDTO interestDTO) {
        InterestDTO updated = interestService.updateInterest(userId, interestDTO);

        if (updated == null) {
            return buildResponse(null, HttpStatus.NOT_FOUND, "Interest not found");
        }

        return buildResponse(updated, HttpStatus.OK, "Interest updated successfully");
    }

//    // ---------------- DELETE Interest ----------------
//    @Override
//    public ResponseEntity<UnifiedApiResponse> interestsIdDelete(String xTenantID, Long userId) {
//        boolean deleted = interestService.deleteInterest(userId);
//
//        if (!deleted) {
//            return buildResponse(null, HttpStatus.NOT_FOUND, "Interest not found");
//        }
//
//        return buildResponse(null, HttpStatus.NO_CONTENT, "Interest deleted successfully");
//    }

// ---------------- ENUM ENDPOINTS ----------------

    @Override
    public ResponseEntity<List<String>> interestsAdventureTravelsGet() {
        List<String> options = Arrays.stream(Adventure_Travel.values())
                .map(Enum::name)
                .toList();
        return ResponseEntity.ok(options);
    }

    @Override
    public ResponseEntity<List<String>> interestsLifestylePersonalitiesGet() {
        List<String> options = Arrays.stream(Lifestyle_Personality.values())
                .map(Enum::name)
                .toList();
        return ResponseEntity.ok(options);
    }

    @Override
    public ResponseEntity<List<String>> interestsSportsFitnessGet() {
        List<String> options = Arrays.stream(Sports_Fitness.values())
                .map(Enum::name)
                .toList();
        return ResponseEntity.ok(options);
    }


}
