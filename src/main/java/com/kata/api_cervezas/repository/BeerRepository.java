package com.kata.api_cervezas.repository;

import com.kata.api_cervezas.model.Beer; // <--- IMPRESCINDIBLE
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BeerRepository extends JpaRepository<Beer, Long> {
}
