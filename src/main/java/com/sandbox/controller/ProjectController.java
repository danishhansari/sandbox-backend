package com.sandbox.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
public class ProjectController {


    @GetMapping
    public String executeCommand(){

        StringBuilder output  = new StringBuilder();
        ProcessBuilder processBuilder = new ProcessBuilder();

        // For Linux, wrap the command in "sh -c" to handle complex commands, pipes, etc.
        String os = System.getProperty("os.name").toLowerCase();
        UUID uuid = UUID.randomUUID();

        String projectId  = uuid.toString();
        System.out.println("New project Id is projectId " + projectId);
        try {
            Files.createDirectories(Paths.get(System.getProperty("user.dir") + "/projects"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (os.contains("win")) {
            processBuilder = new ProcessBuilder("cmd.exe", "/c", " cd projects " + " && npm create vite@latest " + projectId + " -- --template react-ts");
        } else {
            processBuilder = new ProcessBuilder("sh", "-c", " cd projects && npm create vite@latest " + projectId);
        }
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

        return output.toString();
    }

}
