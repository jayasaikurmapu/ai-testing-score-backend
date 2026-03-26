@Service
public class EvaluationService {

    @Autowired
    private TestResultRepository repo;

    public List<TestResult> runTests() throws Exception {

        // Call Python API
        URL url = new URL("http://localhost:8000/run-tests");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        String response = in.lines().collect(Collectors.joining());

        ObjectMapper mapper = new ObjectMapper();
        List<TestResult> results = Arrays.asList(
                mapper.readValue(response, TestResult[].class)
        );

        repo.saveAll(results);

        return results;
    }
}