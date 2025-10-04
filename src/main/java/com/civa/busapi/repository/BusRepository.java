package com.civa.busapi.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.civa.busapi.model.Bus;


public interface BusRepository extends JpaRepository<Bus, Long> {
    @Query("SELECT b FROM Bus b JOIN FETCH b.brand")
    Page<Bus> findAll(Pageable pageable);
    Bus findById(long id);
    void deleteById(long id);
}
