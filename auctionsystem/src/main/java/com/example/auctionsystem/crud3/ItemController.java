package com.example.auctionsystem.crud3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(allowedHeaders = "*")
@RequestMapping("/items")
public class ItemController {
    @Autowired
    private ItemService itemService;
    @PostMapping("/create")
    public String createItem(@RequestBody ItemDTO itemDTO) {
        return itemService.createItem(itemDTO);
    }
    @GetMapping("/get/{id}")
    public ItemDTO getItem(@PathVariable Long id) {
        return itemService.getItem(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        return itemService.deleteItem(id);
    }
    @PutMapping("/update/{id}")
    public String updateItem(@PathVariable Long id, @RequestBody ItemDTO itemDTO) {
        return itemService.updateItem(id, itemDTO);
    }
    @GetMapping("/getAll")
    public List<ItemDTO> getAllItems() {
        return itemService.getAllItems();
    }
}

