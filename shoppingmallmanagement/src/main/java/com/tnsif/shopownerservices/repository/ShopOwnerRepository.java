package com.tnsif.shopownerservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.shopownerservices.entity.ShopOwner;

public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Integer> {
}

