package com.tnsif.shopownerservices.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.shopownerservices.entity.ShopOwner;
import com.tnsif.shopownerservices.repository.ShopOwnerRepository;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository repo;

    public List<ShopOwner> listAll() {
        return repo.findAll();
    }

    public void save(ShopOwner owner) {
        repo.save(owner);
    }

    public ShopOwner get(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public void update(ShopOwner owner) {
        repo.save(owner);
    }
}
