package springaop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springaop.dto.ItemRequestDto;
import springaop.dto.ItemResponseDto;
import springaop.entity.Item;
import springaop.service.ItemService;

import java.util.List;

// client <-> controller (ItemDto) <-> service (ItemDto) <-> dao(Item) <-> repository (Item) <-> DB (item)
// Item -> id, adminAddress


// HttpStatus codes
// homework:- ItemNotFound, InvalidItem ("Item not valid") extends RuntimeException

// RestAPIs practices, @PathVariable, @RequestParam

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
    public List<ItemResponseDto> getAllItems() {
        return itemService.getAllItems();
    }

    // GET /items/1
    @GetMapping("/id/{id}") // localhost:8080/v1/items/abc
    public ItemResponseDto getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }

    // GET /items/category/starters
    @GetMapping("/category/{category}")
    public List<ItemResponseDto> getItemsByCategory(@PathVariable String category) {
        return itemService.getItemsByCategory(category);
    }

    // GET /items/search?name=paneer
    @GetMapping("/search")
    public List<ItemResponseDto> searchItems(@RequestParam String name) {
        return itemService.searchItems(name);
    }

    // POST /items
    @PostMapping
    public Item addItem(@RequestBody ItemRequestDto item) {
//        return itemService.addItem(item);
        return null;
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ItemResponseDto> getItemByName(@PathVariable String name){
        try{
            ItemResponseDto itemFound = itemService.getItemByName(name);
            return new ResponseEntity<>(itemFound, HttpStatus.OK);
        }catch (Exception ex){
            return new ResponseEntity<>(new ItemResponseDto(), HttpStatus.NOT_FOUND);
        }

    }

}
