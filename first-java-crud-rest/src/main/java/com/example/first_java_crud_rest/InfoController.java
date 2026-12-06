package com.example.first_java_crud_rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    public record Info(String studentId, String applicationName, String version) {
    }

    private final String studentId;
    private final String applicationName;
    private final String version;

    public InfoController(@Value("${app.student-id}") String studentId,
                          @Value("${spring.application.name}") String applicationName,
                          @Value("${app.version}") String version) {
        this.studentId = studentId;
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping
    public Info info() {
        return new Info(studentId, applicationName, version);
    }
}
