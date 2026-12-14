package food;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

// Checks the HTTP contract between order-service and menu-service.
class RestMenuClientTest {

    @Test
    void readsPriceFromMenuService() {
        RestTemplate rt = new RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.createServer(rt);
        server.expect(requestTo("http://menu:8081/menu/price?item=pizza"))
              .andRespond(withSuccess("120.0", MediaType.APPLICATION_JSON));

        assertEquals(120.0, new RestMenuClient(rt, "http://menu:8081").getPrice("pizza"));
        server.verify();
    }

    @Test
    void emptyBodyMeansNotOnMenu() {
        RestTemplate rt = new RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.createServer(rt);
        server.expect(requestTo("http://menu:8081/menu/price?item=sushi")).andRespond(withSuccess());

        assertNull(new RestMenuClient(rt, "http://menu:8081").getPrice("sushi"));
    }
}
