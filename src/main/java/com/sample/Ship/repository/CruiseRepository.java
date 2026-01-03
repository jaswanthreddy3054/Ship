package com.sample.Ship.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.Ship.model.CruisePackage;

@Repository
public interface CruiseRepository extends JpaRepository<CruisePackage, Integer> {
}
