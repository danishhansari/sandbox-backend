package com.sandbox.controller;


import com.sandbox.dto.ProjectTreeDTO;
import com.sandbox.service.ProjectService;
import com.sandbox.util.FileNode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.util.*;

@RestController
@RequestMapping("/projects")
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



    @GetMapping("/{projectId}/tree")
    public ResponseEntity<ProjectTreeDTO<FileNode>> fileTree(
            @PathVariable String projectId,
            @RequestParam(required = false) String path) {

        File base = new File(System.getProperty("user.dir"), "projects/" + projectId);
        File dir = path == null ? base : new File(base, path);

        FileNode tree = projectService.buildTree(dir, path == null ? "" : path);

        ProjectTreeDTO<FileNode> response = new ProjectTreeDTO<>(true,
                "Project tree fetched successfully", tree);

        return ResponseEntity.ok(response);
    }
}
