package com.ai.backend.repository;

import com.ai.backend.domain.task.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByMeetingId(Long meetingId);
}
