package com.civa.busapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.civa.busapi.dto.request.BrandRequest;
import com.civa.busapi.dto.response.BrandResponse;
import com.civa.busapi.model.Brand;

@Mapper(componentModel = "spring")
public interface BrandMapper {
    @Mapping(target = "id", ignore = true)
    Brand toBrandEntity(BrandRequest request);
    
    BrandResponse toBrandResponse(Brand brand);
}
