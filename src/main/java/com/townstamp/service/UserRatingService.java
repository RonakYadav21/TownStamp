package com.townstamp.service;

import com.townstamp.entity.UserRating;
import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.AverageRatingResponseDTO;
import com.townstamp.repository.UserRatingRepository;
import com.townstamp.repository.signupRepository;
import com.townstamp.util.LoggedInUserUtil;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserRatingService {

    private final UserRatingRepository userRatingRepository;
    private final signupRepository signupRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    public UserRatingService(UserRatingRepository userRatingRepository,
                             signupRepository signupRepository,
                             LoggedInUserUtil loggedInUserUtil) {
        this.userRatingRepository = userRatingRepository;
        this.signupRepository = signupRepository;
        this.loggedInUserUtil = loggedInUserUtil;
    }

    public signupRepository getSignupRepository() {
        return signupRepository;
    }

    // ✅ Create or update user rating
    public UserRating createRating(UserRating rating) {
        Long raterId = loggedInUserUtil.getCurrentUser().getId();
        Signup rater = signupRepository.findById(raterId)
                .orElseThrow(() -> new RuntimeException("Rater user not found with id: " + raterId));

        // ✅ Fetch the rated user from DB using ratedUser.id
        Signup ratedUser = signupRepository.findById(rating.getRatedUser().getId())
                .orElseThrow(() -> new RuntimeException("Rated user not found with id: " + rating.getRatedUser().getId()));

        rating.setRater(rater);
        rating.setRatedUser(ratedUser);
        rating.setCreatedAt(LocalDateTime.now());

        // ✅ Check if this rater already rated the same user
        Optional<UserRating> existing = userRatingRepository
                .findByRaterIdAndRatedUserId(raterId, ratedUser.getId());

        if (existing.isPresent()) {
            // Update existing rating
            UserRating oldRating = existing.get();
            oldRating.setRating(rating.getRating());
            oldRating.setCreatedAt(LocalDateTime.now());

            System.out.println("✅ Updated Rating for Rated User ID: " + ratedUser.getId());
            return userRatingRepository.save(oldRating);
        } else {
            // Create new rating
            UserRating saved = userRatingRepository.save(rating);
            System.out.println("✅ New Rating Created for Rated User ID: " + saved.getRatedUser().getId());
            return saved;
        }
    }


    // ✅ Get all ratings
    public List<UserRating> getAllRatings() {
        return userRatingRepository.findAll();
    }

    // ✅ Get rating by ID
    public Optional<UserRating> getRatingById(Long id) {
        return userRatingRepository.findById(id);
    }

    // ✅ Delete rating
    public void deleteRating(Long id) {
        if (!userRatingRepository.existsById(id)) {
            throw new RuntimeException("Rating not found with id: " + id);
        }
        userRatingRepository.deleteById(id);
    }

    // ✅ Get average rating for a user
    public AverageRatingResponseDTO getAverageRatingForUser(Long ratedUserId) {
        List<UserRating> ratings = userRatingRepository.findByRatedUserId(ratedUserId);

        double baseRating = 5.0;
        int totalRatings = ratings.size();


//        if (ratings.isEmpty()) {
//            throw new RuntimeException("No ratings found for user with id: " + ratedUserId);
//        }

        double sumOfRatings = ratings.stream()
                .mapToInt(UserRating::getRating)
                .sum();

        double average = (baseRating + sumOfRatings) / (totalRatings + 1);


        AverageRatingResponseDTO response = new AverageRatingResponseDTO();
        response.setRatedUserId(ratedUserId);
        response.setAverageRating((float) average);
        response.setTotalRatings(totalRatings);

        return response;
    }


}
