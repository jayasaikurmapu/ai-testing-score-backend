public interface TestResultRepository extends JpaRepository<TestResult, Long> {
    List<TestResult> findByRunId(String runId);
}