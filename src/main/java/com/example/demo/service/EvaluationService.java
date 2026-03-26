package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.net.URL;
import java.net.HttpURLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Arrays;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.demo.entity.TestResult;
import com.example.demo.reporsitory.TestResultRepository;

@Service
public class EvaluationService {

    @Autowired
    private TestResultRepository repo;

    public List<TestResult> runTests() throws Exception {

        // Call Python API
        URL url = new URL("http://localhost:8000/run-tests");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);

        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String response = in.lines().collect(Collectors.joining());

            ObjectMapper mapper = new ObjectMapper();
            List<TestResult> results = Arrays.asList(
                    mapper.readValue(response, TestResult[].class)
            );

            repo.saveAll(results);

            return results;
        } finally {
            conn.disconnect();
        }
    }

    public List<TestResult> getResults(String runId) {
        return repo.findByRunId(runId);
    }
}