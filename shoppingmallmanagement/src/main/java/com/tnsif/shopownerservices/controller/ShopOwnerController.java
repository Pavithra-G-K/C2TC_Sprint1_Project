package com.tnsif.shopownerservices.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tnsif.shopownerservices.entity.ShopOwner;
import com.tnsif.shopownerservices.service.ShopOwnerService;
import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/shopowners")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService service;

    @GetMapping
    public List<ShopOwner> list() {
        return service.listAll();
    }

    @PostMapping
    public void add(@RequestBody ShopOwner owner) {
        service.save(owner);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShopOwner> get(@PathVariable Integer id) {
        try {
            ShopOwner owner = service.get(id);
            return new ResponseEntity<>(owner, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShopOwner> update(@PathVariable Integer id, @RequestBody ShopOwner updatedOwner) {
        try {
            ShopOwner exist = service.get(id);
            exist.setOwnerName(updatedOwner.getOwnerName());
            exist.setShopName(updatedOwner.getShopName());
            exist.setCity(updatedOwner.getCity());
            exist.setPhone(updatedOwner.getPhone());
            exist.setEmail(updatedOwner.getEmail());
            exist.setShopType(updatedOwner.getShopType());
            service.update(exist);
            return new ResponseEntity<>(exist, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
