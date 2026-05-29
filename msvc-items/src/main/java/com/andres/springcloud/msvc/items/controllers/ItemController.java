package com.andres.springcloud.msvc.items.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.andres.springcloud.msvc.items.models.Item;
import com.andres.springcloud.msvc.items.services.ItemService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class ItemController {

    private final ItemService itemService;

    public ItemController(@Qualifier("itemServiceWebClient") ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<?> list() {
        return ResponseEntity.ok(this.itemService.findAll());
    }
    
    @GetMapping("{id}")
    public ResponseEntity<?> details(@PathVariable long id) {
        Optional<Item> itemOptinal = this.itemService.findById(id);
        if (itemOptinal.isPresent()) {
            return ResponseEntity.ok(itemOptinal.get());
        }
        return ResponseEntity.notFound().build();
    }
}
