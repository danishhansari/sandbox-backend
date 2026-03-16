package com.sandbox.service;

import com.sandbox.util.FileNode;

import java.io.File;
import java.util.UUID;

public interface ProjectService {
    UUID createProject();
    FileNode buildTree(File file, String relativePath);
}
