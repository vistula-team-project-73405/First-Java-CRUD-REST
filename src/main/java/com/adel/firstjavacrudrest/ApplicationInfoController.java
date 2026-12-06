package com.adel.firstjavacrudrest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class ApplicationInfoController {

    public record ApplicationInfo(String studentId, String applicationName, String version) {
    }

    private final String studentId;
    private final String applicationName;
    private final String version;

    public ApplicationInfoController(
            @Value("${app.student-id}") String studentId,
            @Value("${spring.application.name}") String applicationName,
            @Value("${app.version}") String version) {
        this.studentId = studentId;
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping
    public ApplicationInfo getApplicationInfo() {
        return new ApplicationInfo(studentId, applicationName, version);
    }
}
