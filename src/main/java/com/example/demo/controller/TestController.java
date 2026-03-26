package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.TestResult;
import com.example.demo.service.EvaluationService;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin
public class TestController {

    @Autowired
    private EvaluationService service;

    @GetMapping("/run")
    public List<TestResult> runTests() throws Exception {
        return service.runTests();
    }

    @GetMapping("/results/{runId}")
    public List<TestResult> getResults(@PathVariable String runId) {
        return service.getResults(runId);
    }

    @GetMapping("/all")
    public List<TestResult> getAllResults() {
        return service.getAllResults();
    }

}