package com.appdev.firstcrud.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appdev.firstcrud.demo.entity.ItemEntity;
import com.appdev.firstcrud.demo.repository.ItemRepository;

@Service
public class ItemService {

    @Autowired
    private ItemRepository irepo;

    // CREATE
    public ItemEntity postItem(ItemEntity item) {
        return irepo.save(item);
    }

    // READ
    public List<ItemEntity> getAllItems() {
        return irepo.findAll();
    }

    // UPDATE
    public ItemEntity putItem(int id, ItemEntity newItemDetails) {

        ItemEntity item = irepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item " + id + " not found."));

        item.setName(newItemDetails.getName());
        item.setUnit(newItemDetails.getUnit());
        item.setPrice(newItemDetails.getPrice());

        return irepo.save(item);
    }

    // DELETE
    public String deleteItem(int id) {

        if (irepo.existsById(id)) {
            irepo.deleteById(id);
            return "Item " + id + " deleted successfully.";
        }

        return "Item " + id + " does not exist.";
    }
}