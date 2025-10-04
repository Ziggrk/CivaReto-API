package com.civa.busapi.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.civa.busapi.dto.request.BusRequest;
import com.civa.busapi.dto.response.BusResponse;
import com.civa.busapi.mapper.BusMapper;
import com.civa.busapi.model.Brand;
import com.civa.busapi.model.Bus;
import com.civa.busapi.repository.BrandRepository;
import com.civa.busapi.repository.BusRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BusService {
    private final BusRepository busRepository;
    private final BrandRepository brandRepository;
    private final BusMapper busMapper;

    public Page<BusResponse> getAllBuses(Pageable pageable) {
        Page<Bus> buses = busRepository.findAll(pageable);

        buses.forEach(bus -> {
            Optional<Brand> brand = brandRepository.findById(bus.getBrand().getId());
                bus.setBrand(brand.orElse(null));
        });

        return buses.map(busMapper::toBusResponse);
    }

    public BusResponse getBusById(long id) {
        Bus bus = busRepository.findById(id);
        Optional<Brand> brand = brandRepository.findById(bus.getBrand().getId());

        bus.setBrand(brand.orElse(null));
        return busMapper.toBusResponse(bus);
    }

    public void deleteBusById(long id) {
        busRepository.deleteById(id);
    }

    public BusResponse saveBus(BusRequest bus) throws Exception {
        Bus busEntity = busMapper.toBusEntity(bus);

        Brand brand = brandRepository.findById(bus.brandId());
        if (brand == null) {
            throw new Exception("Marca no encontrada");
        }
        busEntity.setBrand(brand);

        Bus savedBus = busRepository.save(busEntity);
        
        return busMapper.toBusResponse(savedBus);
    }

    public BusResponse changeBusStatus(long id) {
        Bus bus = busRepository.findById(id);
        if (bus != null) {
            bus.setActive(!bus.isActive());
            Bus updatedBus = busRepository.save(bus);
            return busMapper.toBusResponse(updatedBus);
        }
        return null;
    }
}
