package com.javarush.jira.bugtracking.task;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TaskTagService {
    private final TaskRepository taskRepository;


    @Transactional
    public void addTags(Long taskId, Set<String> newTags) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));

        validateTags(newTags);

        task.getTags().addAll(newTags);
        taskRepository.save(task);
    }

    @Transactional
    public void removeTags(Long taskId, Set<String> tagsToRemove) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));

        task.getTags().removeAll(tagsToRemove);
        taskRepository.save(task);
    }


    @Transactional
    public void setTags(Long taskId, Set<String> newTags) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));

        validateTags(newTags);
        task.setTags(new HashSet<>(newTags));
        taskRepository.save(task);
    }


    public Set<String> getTags(Long taskId) {
        return taskRepository.findById(taskId)
                .map(Task::getTags)
                .orElseThrow(() -> new EntityNotFoundException("Task not found"));
    }


    private void validateTags(Set<String> tags) {
        if (tags == null) return;

        for (String tag : tags) {
            if (tag.length() < 2 || tag.length() > 32) {
                throw new ValidationException("Tag must be between 2 and 32 characters");
            }
            if (!tag.matches("^[a-zA-Z0-9_-]+$")) {
                throw new ValidationException("Tag can only contain letters, numbers, underscores and hyphens");
            }
        }
    }
}