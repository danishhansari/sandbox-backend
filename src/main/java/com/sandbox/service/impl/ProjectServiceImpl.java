package com.sandbox.service.impl;

import com.sandbox.service.ProjectService;
import com.sandbox.util.FileNode;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ProjectServiceImpl implements ProjectService {


    public UUID createProject() {
        StringBuilder output  = new StringBuilder();
        ProcessBuilder processBuilder = new ProcessBuilder();

        String os = System.getProperty("os.name").toLowerCase();

        UUID projectId  = UUID.randomUUID();
        System.out.println("New project Id is projectId " + projectId);
        Path projectDir = Paths.get(System.getProperty("user.dir"), "projects");
        try {
            Files.createDirectories(projectDir);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (os.contains("win")) {
            processBuilder = new ProcessBuilder("cmd.exe", "/c", " npm create vite@latest " + projectId + " -- --template react-ts");
        } else {
            processBuilder = new ProcessBuilder("sh", "-c", " npm create vite@latest " + projectId);
        }
        processBuilder.directory(projectDir.toFile());
        processBuilder.redirectErrorStream(true); // Merge standard error and standard output

        try {
            Process process = processBuilder.start();

            // Read the output from the process
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append("\n");
            }

            // Wait for the process to complete and check the exit value
            int exitVal = process.waitFor();
            if (exitVal == 0) {
                System.out.println("Command executed successfully.");
            } else {
                System.err.println("Command execution failed with exit code: " + exitVal);
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return projectId;
    }


        public FileNode buildTree(File file, String relativePath) {
            FileNode node = new FileNode(
                    file.getName(),
                    relativePath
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
