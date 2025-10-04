package com.civa.busapi.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.civa.busapi.dto.request.BusRequest;
import com.civa.busapi.dto.response.BusResponse;
import com.civa.busapi.service.BusService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bus")
@RequiredArgsConstructor
public class BusController {
    private final BusService busService;

    @GetMapping
    public Page<BusResponse> getAllBuses(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);

        return busService.getAllBuses(pageable);
    }

    @GetMapping("/{id}")
    public BusResponse getBusById(@PathVariable long id) {
        return busService.getBusById(id);
    }

    @PostMapping
    public BusResponse createBus(@RequestBody BusRequest bus) throws Exception {
        return busService.saveBus(bus);
    }

    @PostMapping("/{id}/toggle-status")
    public BusResponse changeBusStatus(@PathVariable long id) {
        return busService.changeBusStatus(id);
    }
}
