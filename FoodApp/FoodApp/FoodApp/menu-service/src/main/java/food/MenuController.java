package food;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Only job: HTTP in/out. Depends on the MenuRepository abstraction. */
@RestController
public class MenuController {
    private final MenuRepository menu;

    public MenuController(MenuRepository menu) {
        this.menu = menu;
    }

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        return menu.findPrice(item);
    }
}
