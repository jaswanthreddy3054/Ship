package com.sample.Ship.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sample.Ship.model.CabinReservation;

public interface CabinRepository extends JpaRepository<CabinReservation, Integer> {
}
