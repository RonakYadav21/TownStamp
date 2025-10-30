package com.townstamp.delegate;

import com.townstamp.APIs.UserRating.UserRatingsApiDelegate;
import com.townstamp.entity.Signup;
import com.townstamp.entity.UserRating;
import com.townstamp.entityDTO.*;
import com.townstamp.mapper.UserRatingMapper;
import com.townstamp.service.UserRatingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserRatingsApiDelegateImpl implements UserRatingsApiDelegate {


    private final UserRatingService userRatingService;
    private final UserRatingMapper mapper;

    public UserRatingsApiDelegateImpl(UserRatingService userRatingService, UserRatingMapper mapper) {
        this.userRatingService = userRatingService;
        this.mapper = mapper;
    }

    // ✅ Create rating
    @Override
    public ResponseEntity<UnifiedApiResponse> createUserRating(String xTenantID, UserRatingRequestDTO dto) {
        if (dto.getRating() == null) dto.setRating(5);

        UserRating entity = mapper.toEntity(dto);
        Signup ratedUser = userRatingService.getSignupRepository()
                .findById(dto.getRatedUserId())
                .orElseThrow(() -> new RuntimeException("Rated user not found with id: " + dto.getRatedUserId()));

        // 🟢 Step 3: Set the rated user into entity
        entity.setRatedUser(ratedUser);

        UserRating saved = userRatingService.createRating(entity);

        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setData(mapper.toResponseDto(saved));
        response.setMeta(new ErrorResponse()
                .error(null)
                .httpResponse(HttpStatus.CREATED.name())
                .responseCode(HttpStatus.CREATED.value()));

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // ✅ Get all ratings
    @Override
    public ResponseEntity<UnifiedApiResponse> getAllUserRatings(String xTenantID) {
        List<UserRating> list = userRatingService.getAllRatings();

        UnifiedApiResponse response = new UnifiedApiResponse();
        response.setData(mapper.toResponseDtoList(list));
        response.setMeta(new ErrorResponse()
                .error(null)
                .httpResponse(HttpStatus.OK.name())
                .responseCode(HttpStatus.OK.value()));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // ✅ Get rating by ID
    @Override
    public ResponseEntity<UnifiedApiResponse> getUserRatingById(String xTenantID, Long id) {
        Optional<UserRating> optional = userRatingService.getRatingById(id);

        UnifiedApiResponse response = new UnifiedApiResponse();
        ErrorResponse meta = new ErrorResponse();

        if (optional.isPresent()) {
            response.setData(mapper.toResponseDto(optional.get()));
            meta.error(null)
                    .httpResponse(HttpStatus.OK.name())
                    .responseCode(HttpStatus.OK.value());
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            meta.error("Rating not found")
                    .httpResponse(HttpStatus.NOT_FOUND.name())
                    .responseCode(HttpStatus.NOT_FOUND.value());
            response.setMeta(meta);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // ✅ Delete rating
    @Override
    public ResponseEntity<Void> deleteUserRating(String xTenantID, Long id) {
        userRatingService.deleteRating(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // ✅ Average rating
    @Override
    public ResponseEntity<AverageRatingResponseDTO> getAverageRating(String xTenantID, Long ratedUserId) {
        AverageRatingResponseDTO dto = userRatingService.getAverageRatingForUser(ratedUserId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


}
