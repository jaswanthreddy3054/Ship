package com.sample.Ship.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.Ship.model.CruisePackage;
import com.sample.Ship.repository.CruiseRepository;

@Service
public class CruiseServiceImpl implements CruiseService {

    @Autowired
    private CruiseRepository cruiseRepository;

    @Override
    public void addCruisePackage(CruisePackage cruisePackage) {
        cruiseRepository.save(cruisePackage);
    }

    @Override
    public void updateCruisePackage(CruisePackage cruisePackage) {
        cruiseRepository.save(cruisePackage);
    }

    @Override
    public CruisePackage getCruiseById(int id) {
        return cruiseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cruise not found"));
    }

    @Override
    public List<CruisePackage> getAllCruises() {
        return cruiseRepository.findAll();
    }
}
