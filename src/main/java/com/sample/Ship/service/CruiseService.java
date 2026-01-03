package com.sample.Ship.service;

import java.util.List;
import com.sample.Ship.model.CruisePackage;

public interface CruiseService {

    void addCruisePackage(CruisePackage cruisePackage);

    void updateCruisePackage(CruisePackage cruisePackage);

    CruisePackage getCruiseById(int id);

    List<CruisePackage> getAllCruises();
}
