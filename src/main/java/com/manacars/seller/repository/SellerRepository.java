package com.manacars.seller.repository;


import com.manacars.seller.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    List<Seller> findByActiveTrue();

    boolean existsByPhone(String phone);
}

