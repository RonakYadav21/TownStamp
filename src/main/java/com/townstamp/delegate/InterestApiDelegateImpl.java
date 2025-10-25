package com.townstamp.delegate;

import com.townstamp.APIs.UserInterest.InterestsApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.InterestDTO;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.InterestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class InterestApiDelegateImpl implements InterestsApiDelegate {

    @Autowired
    private InterestService interestService;

    // ---------------- CREATE Interest ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsPost(String xTenantID, Long userId, InterestDTO interestDTO) {
        try {
            InterestDTO created = interestService.createInterest(userId, interestDTO);

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(null);
            response.setData(created);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            return buildErrorResponse(e);
        }
    }

    // ---------------- GET Interest by userId ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsIdGet(String xTenantID, Long userId) {
        try {
            InterestDTO dto = interestService.getInterest(userId).orElse(null);

            if (dto == null) {
                return buildNotFoundResponse("Interest not found");
            }

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(null);
            response.setData(dto);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return buildErrorResponse(e);
        }
    }

    // ---------------- UPDATE Interest ----------------
    @Override
    public ResponseEntity<UnifiedApiResponse> interestsIdPut(String xTenantID, Long userId, InterestDTO interestDTO) {
        try {
            InterestDTO updated = interestService.updateInterest(userId, interestDTO);

            if (updated == null) {
                return buildNotFoundResponse("Interest not found");
            }

            UnifiedApiResponse response = new UnifiedApiResponse();
            response.setMeta(null);
            response.setData(updated);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return buildErrorResponse(e);
        }
    }

    // ---------------- DELETE Interest ----------------
    @Override
    public ResponseEntity<Void> interestsIdDelete(String xTenantID, Long userId) {
        try {
            boolean deleted = interestService.deleteInterest(userId);

            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // ---------------- Helper Methods ----------------
    private ResponseEntity<UnifiedApiResponse> buildErrorResponse(Exception e) {
        ErrorResponse error = new ErrorResponse();
        error.setError("Internal server error: " + e.getMessage());
        error.setResponseCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.setHttpResponse(HttpStatus.INTERNAL_SERVER_ERROR.name());

        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(error);
        response.setData(null);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private ResponseEntity<UnifiedApiResponse> buildNotFoundResponse(String message) {
        ErrorResponse error = new ErrorResponse();
        error.setError(message);
        error.setResponseCode(HttpStatus.NOT_FOUND.value());
        error.setHttpResponse(HttpStatus.NOT_FOUND.name());

        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setMeta(error);
        response.setData(null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
