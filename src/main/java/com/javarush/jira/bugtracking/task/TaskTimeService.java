package com.javarush.jira.bugtracking.task;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskTimeService {
    private final ActivityRepository activityRepository;

    public Duration getDevelopmentTime(Long taskId) {
        log.info("Calculating development time for task {}", taskId);

        Optional<Activity> startDev = activityRepository
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "in_progress");

        Optional<Activity> endDev = activityRepository
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "ready_for_review");

        if (startDev.isEmpty() || endDev.isEmpty()) {
            log.warn("Development activities not found for task {}", taskId);
            return Duration.ZERO;
        }

        if (endDev.get().getUpdated().isBefore(startDev.get().getUpdated())) {
            log.error("Invalid time sequence for task {}", taskId);
            return Duration.ZERO;
        }

        return Duration.between(
                Objects.requireNonNull(startDev.get().getUpdated()),
                endDev.get().getUpdated()
        );
    }

    public Duration getTestingTime(Long taskId) {
        log.info("Calculating testing time for task {}", taskId);

        Optional<Activity> startTest = activityRepository
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "ready_for_review");

        Optional<Activity> endTest = activityRepository
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "done");

        if (startTest.isEmpty() || endTest.isEmpty()) {
            log.warn("Testing activities not found for task {}", taskId);
            return Duration.ZERO;
        }

        if (endTest.get().getUpdated().isBefore(startTest.get().getUpdated())) {
            log.error("Invalid time sequence for task {}", taskId);
            return Duration.ZERO;
        }

        return Duration.between(
                startTest.get().getUpdated(),
                endTest.get().getUpdated()
        );
    }

    // Вспомогательный метод для форматирования для красивого ответа клиенту
    public String formatDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        return String.format("%d ч. %d мин.", hours, minutes);
    }
}