package com.manacars.seller.service.impl;

import com.manacars.seller.entity.Seller;
import com.manacars.seller.repository.SellerRepository;
import com.manacars.seller.service.SellerService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;

    public SellerServiceImpl(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @Override
    public Seller createSeller(Seller seller) {

        if (seller.getName() == null || seller.getName().isBlank()) {
            throw new IllegalArgumentException("Seller name is required");
        }

        if (seller.getPhone() == null || seller.getPhone().isBlank()) {
            throw new IllegalArgumentException("Seller phone is required");
        }

        if (sellerRepository.existsByPhone(seller.getPhone())) {
            throw new IllegalArgumentException("Seller phone already exists");
        }

        seller.setId(null);
        seller.setVerified(false);
        seller.setActive(true);

        return sellerRepository.save(seller);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Seller> getAllSellers() {
        return sellerRepository.findByActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public Seller getSellerById(Long id) {
        return sellerRepository.findById(id)
                .filter(Seller::getActive)
                .orElseThrow(() ->
                        new RuntimeException("Seller not found with ID: " + id));
    }

    @Override
    public Seller updateSeller(Long id, Seller updatedSeller) {

        Seller existingSeller = getSellerById(id);

        if (updatedSeller.getName() == null
                || updatedSeller.getName().isBlank()) {
            throw new IllegalArgumentException("Seller name is required");
        }

        if (updatedSeller.getPhone() == null
                || updatedSeller.getPhone().isBlank()) {
            throw new IllegalArgumentException("Seller phone is required");
        }

        existingSeller.setName(updatedSeller.getName());
        existingSeller.setPhone(updatedSeller.getPhone());
        existingSeller.setEmail(updatedSeller.getEmail());
        existingSeller.setSellerType(updatedSeller.getSellerType());

        return sellerRepository.save(existingSeller);
    }

    @Override
    public void deactivateSeller(Long id) {

        Seller seller = getSellerById(id);

        seller.setActive(false);

        sellerRepository.save(seller);
    }
}

