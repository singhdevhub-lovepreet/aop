package springaop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import springaop.entity.Item;
import springaop.service.ItemService;

import java.util.List;

@RestController // @RestController, @Service, @Repository, @Component
@RequestMapping("/v1/items") // localhost:8080/v1/items
public class ItemController {
    /*
    - Http status codes
    - try/catch
    - ItemDto
     */

    private final ItemService itemService; // guy (bean) <--- dependency (bean)

    @Autowired
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    } // just declare a constructor, dependency auto come

    // GET
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    // GET /items/1
    @GetMapping("/{id}") // localhost:8080/v1/items/abc
    public Item getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    // GET /items/category/starters
    @GetMapping("/category/{category}")
    public List<Item> getItemsByCategory(@PathVariable String category) {
        return itemService.getItemsByCategory(category);
    }

    // GET /items/search?name=paneer
    @GetMapping("/search")
    public List<Item> searchItems(@RequestParam String name) {
        return itemService.searchItems(name);
    }

    // POST /items
    @PostMapping
    public Item addItem(@RequestBody Item item) {
        return itemService.addItem(item);
    }
}
