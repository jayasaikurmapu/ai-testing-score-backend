package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "test_results")
public class TestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String runId;

    @Column(columnDefinition = "TEXT")
    private String question;

    @Column(columnDefinition = "TEXT")
    private String expected;

    @Column(columnDefinition = "TEXT")
    private String output;

    private Double relevancyScore;
    private Boolean relevancyPass;

    private Double hallucinationScore;
    private Boolean hallucinationPass;

    private LocalDateTime createdAt;

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRunId() { return runId; }
    public void setRunId(String runId) { this.runId = runId; }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getExpected() { return expected; }
    public void setExpected(String expected) { this.expected = expected; }

    public String getOutput() { return output; }
    public void setOutput(String output) { this.output = output; }

    public Double getRelevancyScore() { return relevancyScore; }
    public void setRelevancyScore(Double relevancyScore) { this.relevancyScore = relevancyScore; }

    public Boolean getRelevancyPass() { return relevancyPass; }
    public void setRelevancyPass(Boolean relevancyPass) { this.relevancyPass = relevancyPass; }

    public Double getHallucinationScore() { return hallucinationScore; }
    public void setHallucinationScore(Double hallucinationScore) { this.hallucinationScore = hallucinationScore; }

    public Boolean getHallucinationPass() { return hallucinationPass; }
    public void setHallucinationPass(Boolean hallucinationPass) { this.hallucinationPass = hallucinationPass; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}