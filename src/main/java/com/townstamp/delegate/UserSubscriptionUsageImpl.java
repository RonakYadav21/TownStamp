package com.townstamp.delegate;

import com.townstamp.APIs.UserSubscriptionUsage.SwipesApiDelegate;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.SwipeRequest;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.service.SwipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserSubscriptionUsageImpl implements SwipesApiDelegate {

    @Autowired
    SwipeService swipeService;

    @Override
    public ResponseEntity<UnifiedApiResponse> getUserSwipeUsage(String xTenantID, Integer userId) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.OK.value());

        // Call service layer
        var usageData = swipeService.getUserSwipeUsage(userId.longValue());

        response.setMeta(meta);
        response.setData(usageData);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> handleSwipe(String xTenantID, SwipeRequest swipeRequest) {
        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse()
                .error(null)
                .responseCode(HttpStatus.OK.value());
        swipeService.handleSwipe(swipeRequest.getUserId(), swipeRequest.getDirection().name());
        response.setMeta(meta);
        response.setData("Swipe recorded successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
