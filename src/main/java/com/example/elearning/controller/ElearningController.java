package com.example.elearning.controller;

import com.example.elearning.service.ElearningService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
public class ElearningController {

    private final ElearningService elearningService;

    public ElearningController(ElearningService elearningService) {
        this.elearningService = elearningService;
    }

    @GetMapping("/{id}")
    public String getCourse(@PathVariable String id) {
        // Controller không cần dùng try-catch lồng nhau, giúp code sạch
        return elearningService.getCourseDetail(id);
    }
}
