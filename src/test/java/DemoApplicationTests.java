import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.GenericContainer;
import org.springframework.boot.test.web.client.TestRestTemplate;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DemoApplicationTests {
    @Autowired
    TestRestTemplate restTemplate;

    private GenericContainer<?> devapplike=new GenericContainer<>("devapp")
            .withExposedPorts(8080);
    private GenericContainer<?> prodapplike=new GenericContainer<>("prodapp")
            .withExposedPorts(8081);
    @BeforeAll
    public static void setUp() {
        devapplike.start();
        prodapplike.start();
    }


    @Test
    void contextLoads() {
        ResponseEntity<String> forEntity = restTemplate.getForEntity("http://localhost:" + myapp.getMappedPort(8080), String.class);
        System.out.println(forEntity.getBody());
    }

}