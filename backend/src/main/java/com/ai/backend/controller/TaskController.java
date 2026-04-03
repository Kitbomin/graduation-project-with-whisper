package com.ai.backend.controller;

import com.ai.backend.domain.task.Task;
import com.ai.backend.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    @GetMapping("/{meetingId}")
    public List<Task> getTasks(@PathVariable Long meetingId) {
        return taskRepository.findByMeetingId(meetingId);
    }
}
