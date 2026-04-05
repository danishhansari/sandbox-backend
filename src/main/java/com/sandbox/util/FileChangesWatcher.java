package com.sandbox.util;


import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.nio.file.*;

@Component
public class FileChangesWatcher {

    @PostConstruct
    public void startWatching() {
        new Thread(() -> {
            try {
                Path path = Paths.get(System.getProperty("user.dir"), "projects/89dc1332-b2e1-45b4-a05b-277f39f66822");
                WatchService watchService = FileSystems.getDefault().newWatchService();
                path.register(
                        watchService,
                        StandardWatchEventKinds.ENTRY_CREATE,
                        StandardWatchEventKinds.ENTRY_MODIFY,
                        StandardWatchEventKinds.ENTRY_DELETE
                );
                while (true) {
                    WatchKey key = watchService.take();
                    for (WatchEvent<?> event : key.pollEvents()) {
                        System.out.println(event.kind() + ": " + event.context());
                    }
                    key.reset();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}