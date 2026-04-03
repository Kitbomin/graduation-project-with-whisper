package com.ai.backend.controller;

import com.ai.backend.service.AiService;
import com.ai.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;
    private final TaskService taskService;

    /*
    @PostMapping("/process")
    public ResponseEntity<?> process(@RequestParam(value = "file", required = false) MultipartFile file) {
        System.out.println("file = " + file);

        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("파일이 없음");
        }

        Map<String, Object> result = aiService.processAudio(file);


        return ResponseEntity.ok(result);
    }

     */

    @PostMapping("/process/{meetingId}")
    public ResponseEntity<?> process(
            @PathVariable Long meetingId, @RequestParam("file") MultipartFile file
    ) {
        Map<String, Object> result = aiService.processAudio(file);

        taskService.saveTasks(meetingId, result);

        return ResponseEntity.ok(result);
    }


}
