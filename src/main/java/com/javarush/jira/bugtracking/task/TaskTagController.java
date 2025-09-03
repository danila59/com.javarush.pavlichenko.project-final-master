package com.javarush.jira.bugtracking.task;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/tasks/{taskId}/tags")
@RequiredArgsConstructor
public class TaskTagController {

    private final TaskTagService taskTagService;


    @GetMapping
    public Set<String> getTags(@PathVariable Long taskId) {
        return taskTagService.getTags(taskId);
    }


    @PostMapping
    public ResponseEntity<Void> addTags(
            @PathVariable Long taskId,
            @RequestBody Set<String> tags) {
        taskTagService.addTags(taskId, tags);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> setTags(
            @PathVariable Long taskId,
            @RequestBody Set<String> tags) {
        taskTagService.setTags(taskId, tags);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> removeTags(
            @PathVariable Long taskId,
            @RequestBody Set<String> tags) {
        taskTagService.removeTags(taskId, tags);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{tag}")
    public ResponseEntity<Void> removeTag(
            @PathVariable Long taskId,
            @PathVariable String tag) {
        taskTagService.removeTags(taskId, Set.of(tag));
        return ResponseEntity.ok().build();
    }
}