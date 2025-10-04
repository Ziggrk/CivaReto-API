package com.civa.busapi.service;

import org.springframework.stereotype.Service;

import com.civa.busapi.dto.request.BrandRequest;
import com.civa.busapi.dto.response.BrandResponse;
import com.civa.busapi.mapper.BrandMapper;
import com.civa.busapi.model.Brand;
import com.civa.busapi.repository.BrandRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    public BrandResponse getBrandById(long id) {
        return brandMapper.toBrandResponse(brandRepository.findById(id));
    }

    public void deleteBrandById(long id) {
        brandRepository.deleteById(id);
    }

    public BrandResponse saveBrand(BrandRequest brand) {
        Brand brandEntity = brandMapper.toBrandEntity(brand);
        Brand savedBrand = brandRepository.save(brandEntity);
        return brandMapper.toBrandResponse(savedBrand);
    }
}
