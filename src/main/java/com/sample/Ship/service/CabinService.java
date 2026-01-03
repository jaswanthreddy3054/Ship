//package com.sample.Ship.service;
//
//import java.util.List;
//import com.sample.Ship.model.CabinReservation;
//
//public interface CabinService {
//
//    void bookCabin(CabinReservation reservation);
//
//    void updateCabinBooking(CabinReservation reservation);
//
//    CabinReservation getCabinDetails(int id);
//
//    void cancelCabinBooking(int id);
//
//    List<CabinReservation> getAllCabins();
//}
package com.sample.Ship.service;

import com.sample.Ship.model.CabinReservation;
import java.util.List;

public interface CabinService {

    List<CabinReservation> getAllBookings();

    CabinReservation getCabinDetails(int reservationId);

    void cancelBooking(int reservationId);

    void markCompleted(int reservationId);
}

