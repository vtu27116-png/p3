package com.example.jobportal.service;

import org.springframework.stereotype.Component;

import java.nio.file.Paths;

@Component("templateUtils")
public class TemplateUtils {

    public String filename(String path) {
        if (path == null || path.isBlank()) {
            return "";
        }
        return Paths.get(path).getFileName().toString();
    }
}
