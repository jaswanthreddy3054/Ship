package com.sample.Ship.service;

import com.sample.Ship.model.CabinReservation;
import com.sample.Ship.repository.CabinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabinServiceImpl implements CabinService {

    @Autowired
    private CabinRepository cabinRepository;

    @Override
    public List<CabinReservation> getAllBookings() {
        return cabinRepository.findAll();
    }

    @Override
    public CabinReservation getCabinDetails(int reservationId) {
        return cabinRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    @Override
    public void cancelBooking(int reservationId) {
        CabinReservation cabin = getCabinDetails(reservationId);
        cabin.setStatus(CabinReservation.CabinStatus.CANCELLED);
        cabinRepository.save(cabin);
    }

    @Override
    public void markCompleted(int reservationId) {
        CabinReservation cabin = getCabinDetails(reservationId);
        cabin.setStatus(CabinReservation.CabinStatus.COMPLETED);
        cabinRepository.save(cabin);
    }
}
