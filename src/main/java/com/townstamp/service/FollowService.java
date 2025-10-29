package com.townstamp.service;
import com.townstamp.entity.Follow;
import com.townstamp.entity.Signup;
import com.townstamp.exception.custom.ConflictException;
import com.townstamp.exception.custom.NotFoundException;
import com.townstamp.repository.FollowRepository;
import com.townstamp.repository.signupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FollowService {

    private final FollowRepository followRepository;
    private final signupRepository signupRepository;

    
    public boolean isFollowing(Long followerId, Long followingId) {
        return followRepository.existsByFollowerIdAndFollowingId(followerId, followingId);
    }
    
    
    public String followUser(Long followerId, Long followingId) {
        if (followerId.equals(followingId)) {
            throw new ConflictException("You cannot follow yourself.");
        }

        Signup follower = signupRepository.findById(followerId)
                .orElseThrow(() -> new NotFoundException("Follower not found"));
        Signup following = signupRepository.findById(followingId)
                .orElseThrow(() -> new NotFoundException("User to follow not found"));

        if (followRepository.existsByFollowerAndFollowing(follower, following)) {
            throw new ConflictException("You are already following this user.");
        }

        Follow follow = Follow.builder()
                .follower(follower)
                .following(following)
                .build();

        followRepository.save(follow);
        return "Followed successfully!";
    }

    public String unfollowUser(Long followerId, Long followingId) {
        Signup follower = signupRepository.findById(followerId)
                .orElseThrow(() -> new NotFoundException("Follower not found"));
        Signup following = signupRepository.findById(followingId)
                .orElseThrow(() -> new NotFoundException("User to unfollow not found"));

        followRepository.deleteByFollowerAndFollowing(follower, following);
        return "Unfollowed successfully!";
    }

    public List<Follow> getFollowers(Long userId) {
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return followRepository.findByFollowing(user);
    }

    public List<Follow> getFollowing(Long userId) {
        Signup user = signupRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return followRepository.findByFollower(user);
    }
}
