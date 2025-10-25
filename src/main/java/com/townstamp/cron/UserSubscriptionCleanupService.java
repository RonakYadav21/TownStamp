package com.townstamp.cron;

import com.townstamp.repository.UserSubscriptionUsageRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class UserSubscriptionCleanupService {

    private final UserSubscriptionUsageRepository usageRepository;

    public UserSubscriptionCleanupService(UserSubscriptionUsageRepository usageRepository) {
        this.usageRepository = usageRepository;
    }

    // 🕛 Run every day at midnight (00:00)
    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void cleanOldUsageRecords() {
        LocalDate cutoffDate = LocalDate.now().minusDays(30); // keep last 30 days
        usageRepository.deleteByDateBefore(cutoffDate);
        System.out.println("✅ Old user subscription usage records cleaned up (before " + cutoffDate + ")");
    }
}

