package com.townstamp.repository;

import com.townstamp.entity.Follow;
import com.townstamp.entity.Signup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {

    boolean existsByFollowerAndFollowing(Signup follower, Signup following);

    List<Follow> findByFollower(Signup follower);

    List<Follow> findByFollowing(Signup following);
    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);

    void deleteByFollowerAndFollowing(Signup follower, Signup following);

    // ✅ Add these two methods for follower/following count
    int countByFollowing(Signup following);   // number of users following this user
    int  countByFollower(Signup follower);     // number of users this user follows
}
