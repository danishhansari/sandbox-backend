package com.sandbox.service.impl;

import com.sandbox.service.ProjectService;
import com.sandbox.util.FileNode;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ProjectServiceImpl implements ProjectService {

    static String npmCommand = System.getProperty("os.name").toLowerCase().contains("win") ?
            "npm.cmd"
            : "npm";

    public UUID createProject() {
        UUID projectId  = UUID.randomUUID();
        System.out.println("New project Id is projectId " + projectId);
        Path projectDir = Paths.get(System.getProperty("user.dir"), "projects");

        try {
            Files.createDirectories(projectDir);
            ProcessBuilder processBuilder = new ProcessBuilder(
                npmCommand,
                "create",
                "vite@latest",
                projectId.toString(),
                "--",
                "--template",
                "react-ts"
            );
            processBuilder.directory(projectDir.toFile());
            processBuilder.inheritIO();

            Process process = processBuilder.start();

            if (process.waitFor() != 0) {
                throw new RuntimeException("Project creation failed");
            }

            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        return projectId;
    }




    public FileNode buildTree(File file, String relativePath) {
        FileNode node = new FileNode(
                file.getName(),
                file.getAbsolutePath().replaceAll("[/\\\\]+", "/")
            );

        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File child : files) {
                    node.addChild(
                        buildTree(child, relativePath + "/" + child.getName())
                    );
                }
            }
        }
        return node;
    }
}
