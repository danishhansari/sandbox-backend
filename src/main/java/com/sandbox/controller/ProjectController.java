package com.sandbox.controller;


import com.sandbox.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@CrossOrigin("*")
public class ProjectController {

    ProjectService projectService;

    private ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> executeCommand(){
        UUID projectId = projectService.createProject();
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Project created");
        response.put("projectId", projectId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
