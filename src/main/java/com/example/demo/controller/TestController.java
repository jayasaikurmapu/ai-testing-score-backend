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
}