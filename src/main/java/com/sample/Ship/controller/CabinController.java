package com.sample.Ship.controller;

import com.sample.Ship.model.CabinReservation;
import com.sample.Ship.service.CabinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/cabins")
public class CabinController {

    @Autowired
    private CabinService cabinService;

    // 🔹 VIEW ALL BOOKINGS
    @GetMapping
    public String viewAllBookings(Model model) {
        model.addAttribute("cabins", cabinService.getAllBookings());
        return "cabin-list";
    }

    // 🔹 VIEW SINGLE BOOKING DETAILS
    @GetMapping("/details/{id}")
    public String viewBookingDetails(@PathVariable int id, Model model) {
        model.addAttribute("cabin", cabinService.getCabinDetails(id));
        return "cabin-details";
    }

    // 🔹 MARK BOOKING AS COMPLETED
    @PostMapping("/complete/{id}")
    public String completeBooking(@PathVariable int id) {
        cabinService.markCompleted(id);
        return "redirect:/admin/cabins";
    }

    // 🔹 CANCEL BOOKING
    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable int id) {
        cabinService.cancelBooking(id);
        return "redirect:/admin/cabins";
    }
}
