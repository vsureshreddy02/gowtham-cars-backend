package com.manacars.seller.service;


import com.manacars.seller.entity.Seller;

import java.util.List;

public interface SellerService {

    Seller createSeller(Seller seller);

    List<Seller> getAllSellers();

    Seller getSellerById(Long id);

    Seller updateSeller(Long id, Seller seller);

    void deactivateSeller(Long id);
}
