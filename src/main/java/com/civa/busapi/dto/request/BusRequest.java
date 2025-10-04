package com.civa.busapi.dto.request;

public record BusRequest(
    int busNumber,
    String plate,
    long brandId
) {
}
