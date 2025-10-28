package com.townstamp.delegate;

import com.townstamp.APIs.UserSubscription.UserSubscriptionApiDelegate;
import com.townstamp.entity.UserSubscription;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.UserSubscriptionDTO;
import com.townstamp.entityDTO.UserSubscriptionResponseDTO;
import com.townstamp.mapper.UserSubscriptionMapper;
import com.townstamp.service.UserSubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserSubscriptionApiDelegateImpl implements UserSubscriptionApiDelegate {

    private final UserSubscriptionService userSubscriptionService;
    private final UserSubscriptionMapper mapper;

    public UserSubscriptionApiDelegateImpl(UserSubscriptionService userSubscriptionService, UserSubscriptionMapper mapper) {
        this.userSubscriptionService = userSubscriptionService;
        this.mapper = mapper;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> createUserSubscription(String xTenantID, UserSubscriptionDTO dto) {
        UserSubscription created = userSubscriptionService.createUserSubscription(dto.getPlanId(), dto.getAutoRenew());
        UserSubscriptionResponseDTO responseDTO = mapper.toResponseDto(created);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.CREATED.value());

        response.setMeta(meta);
        response.setData(responseDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> deleteUserSubscription(String xTenantID, Integer id) {
        userSubscriptionService.deleteUserSubscription(id.longValue());

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.NO_CONTENT.value());

        response.setMeta(meta);
        response.setData("User subscription deleted successfully.");

        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getAllUserSubscriptions(String xTenantID) {
        List<UserSubscription> subscriptions = userSubscriptionService.getAllUserSubscriptions();
        List<UserSubscriptionResponseDTO> dtoList = mapper.toResponseDto(subscriptions);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.OK.value());

        response.setMeta(meta);
        response.setData(dtoList);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> getUserSubscriptionById(String xTenantID, Integer id) {
        Optional<UserSubscription> optional = userSubscriptionService.getUserSubscriptionById(id.longValue());

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        if (optional.isPresent()) {
            UserSubscriptionResponseDTO dto = mapper.toResponseDto(optional.get());
            meta.error(null).responseCode(HttpStatus.OK.value());
            response.setMeta(meta);
            response.setData(dto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            meta.error("Subscription not found").responseCode(HttpStatus.NOT_FOUND.value());
            response.setMeta(meta);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> updateUserSubscription(String xTenantID, Integer id, UserSubscriptionDTO dto) {
        UserSubscription entityToUpdate = mapper.toEntity(dto);
        UserSubscription updated = userSubscriptionService.updateUserSubscription(id.longValue(), entityToUpdate);
        UserSubscriptionResponseDTO responseDTO = mapper.toResponseDto(updated);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.OK.value());

        response.setMeta(meta);
        response.setData(responseDTO);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
