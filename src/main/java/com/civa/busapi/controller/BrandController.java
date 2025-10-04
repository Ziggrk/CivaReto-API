package com.civa.busapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.civa.busapi.dto.request.BrandRequest;
import com.civa.busapi.dto.response.BrandResponse;
import com.civa.busapi.service.BrandService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/api/brands")
@RestController
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping("/{id}")
    public BrandResponse getBrandById(@PathVariable long id) {
        return brandService.getBrandById(id);
    }

    @PostMapping
    public BrandResponse createBrand(@RequestBody BrandRequest brand) {
        return brandService.saveBrand(brand);
    }
}
