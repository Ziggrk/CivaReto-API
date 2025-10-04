package com.civa.busapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.civa.busapi.dto.request.BusRequest;
import com.civa.busapi.dto.response.BusResponse;
import com.civa.busapi.model.Bus;

@Mapper(componentModel = "spring")
public interface BusMapper {
    BusResponse toBusResponse(Bus bus);

    @Mapping(target = "id", ignore = true) 
    @Mapping(target = "brand", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "active", ignore = true)
    Bus toBusEntity(BusRequest busRequest);
}
