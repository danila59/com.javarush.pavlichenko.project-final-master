package com.javarush.jira.bugtracking.task;

import com.javarush.jira.TestSecurityConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.annotation.Import;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Import(TestSecurityConfig.class)
class TaskTimeServiceTest {

    @Mock
    private ActivityRepository activityRepository;

    @InjectMocks
    private TaskTimeService taskTimeService;

    @Test
    void getDevelopmentTime_ShouldReturnCorrectDuration() {
        // Given
        Long taskId = 1L;
        LocalDateTime startTime = LocalDateTime.of(2023, 6, 15, 9, 0);
        LocalDateTime endTime = LocalDateTime.of(2023, 6, 15, 17, 0);

        Activity startActivity = new Activity();
        startActivity.setUpdated(startTime);
        startActivity.setStatusCode("in_progress");

        Activity endActivity = new Activity();
        endActivity.setUpdated(endTime);
        endActivity.setStatusCode("ready_for_review");

        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "in_progress"))
                .thenReturn(Optional.of(startActivity));
        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "ready_for_review"))
                .thenReturn(Optional.of(endActivity));

        Duration result = taskTimeService.getDevelopmentTime(taskId);

        assertEquals(Duration.ofHours(8), result);
        verify(activityRepository, times(1))
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "in_progress");
        verify(activityRepository, times(1))
                .findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "ready_for_review");
    }

    @Test
    void getDevelopmentTime_WhenActivitiesNotFound_ShouldReturnZero() {
        Long taskId = 1L;
        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "in_progress"))
                .thenReturn(Optional.empty());
        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "ready_for_review"))
                .thenReturn(Optional.empty());

        Duration result = taskTimeService.getDevelopmentTime(taskId);

        assertEquals(Duration.ZERO, result);
    }

    @Test
    void getTestingTime_ShouldReturnCorrectDuration() {
        Long taskId = 1L;
        LocalDateTime startTime = LocalDateTime.of(2023, 6, 15, 17, 0);
        LocalDateTime endTime = LocalDateTime.of(2023, 6, 16, 14, 30);

        Activity startActivity = new Activity();
        startActivity.setUpdated(startTime);
        startActivity.setStatusCode("ready_for_review");

        Activity endActivity = new Activity();
        endActivity.setUpdated(endTime);
        endActivity.setStatusCode("done");

        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedAsc(taskId, "ready_for_review"))
                .thenReturn(Optional.of(startActivity));
        when(activityRepository.findFirstByTaskIdAndStatusCodeOrderByUpdatedDesc(taskId, "done"))
                .thenReturn(Optional.of(endActivity));

        Duration result = taskTimeService.getTestingTime(taskId);

        assertEquals(Duration.ofHours(21).plusMinutes(30), result);
    }

    @Test
    void formatDuration_ShouldFormatCorrectly() {
        Duration duration = Duration.ofHours(5).plusMinutes(30);
        String result = taskTimeService.formatDuration(duration);
        assertEquals("5 ч. 30 мин.", result);
    }
}