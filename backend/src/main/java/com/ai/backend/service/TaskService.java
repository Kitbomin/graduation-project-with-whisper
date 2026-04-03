package com.ai.backend.service;

import com.ai.backend.domain.enums.Status;
import com.ai.backend.domain.task.Task;
import com.ai.backend.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public void saveTasks(Long meetingId, Map<String, Object> aiResult) {
        List<Map<String, String>> tasks = (List<Map<String, String>>) aiResult.get("tasks");

        for (Map<String, String> t : tasks) {
            Task task = Task.builder()
                    .meetingId(meetingId)
                    .owner(t.get("owner"))
                    .action(t.get("action"))
                    .status(Status.TODO)
                    .build();

            taskRepository.save(task);
        }
    }
}
