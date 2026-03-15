package com.sandbox.service;

import com.sandbox.service.impl.ProjectServiceImpl;
import com.sandbox.util.FileNode;

import java.io.File;
import java.util.UUID;

public interface ProjectService {
    public UUID createProject();
    public FileNode buildTree(File file, String relativePath);
}
