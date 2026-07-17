package com.appdev.firstcrud.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.appdev.firstcrud.demo.entity.ItemEntity;
import com.appdev.firstcrud.demo.service.ItemService;

@RestController
@RequestMapping("/item/api")
@CrossOrigin(origins = "http://localhost:3000")
public class ItemController {

    @Autowired
    private ItemService iserv;

    @GetMapping("/printAuthor")
    public String printAuthor() {
        return "Louise Daniella Quizana";
    }

    // CREATE
    @PostMapping("/postNewItem")
    public ItemEntity postItem(@RequestBody ItemEntity item) {
        return iserv.postItem(item);
    }

    // READ
    @GetMapping("/getAllItems")
    public List<ItemEntity> getAllItems() {
        return iserv.getAllItems();
    }

    // UPDATE
    @PutMapping("/putItem/{id}")
    public ItemEntity putItem(@PathVariable int id,
                              @RequestBody ItemEntity newItemDetails) {

        return iserv.putItem(id, newItemDetails);
    }

    // DELETE
    @DeleteMapping("/deleteItem/{id}")
    public String deleteItem(@PathVariable int id) {
        return iserv.deleteItem(id);
    }
}