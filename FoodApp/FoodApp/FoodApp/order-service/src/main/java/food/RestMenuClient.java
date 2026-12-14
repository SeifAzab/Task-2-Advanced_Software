package food;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/** Only job: call the Menu service over HTTP. */
@Component
public class RestMenuClient implements MenuClient {
    private final RestTemplate http;
    private final String menuUrl;

    public RestMenuClient(RestTemplate http, @Value("${menu.service.url}") String menuUrl) {
        this.http = http;
        this.menuUrl = menuUrl;
    }

    @Override
    public Double getPrice(String item) {
        return http.getForObject(menuUrl + "/menu/price?item={item}", Double.class, item);
    }
}
