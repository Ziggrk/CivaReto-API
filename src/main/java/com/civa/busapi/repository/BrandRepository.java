package com.civa.busapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.civa.busapi.model.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {
    Brand findById(long id);
    void deleteById(long id);
}