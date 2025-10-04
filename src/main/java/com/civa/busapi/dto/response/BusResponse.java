package com.civa.busapi.dto.response;

public record BusResponse (
    long id,
    int busNumber,
    String plate,
    BrandResponse brand,
    boolean active,
    String createdDate
){
}
