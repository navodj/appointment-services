package com.example.appointmentservices.controller;

import com.example.appointmentservices.entity.Appointment;
import com.example.appointmentservices.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
//@RequestMapping("/rest-app")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;


    // Get all appointments
    @GetMapping(path = "/appointments")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    // Get appointment by id
    @GetMapping(path = "/appointments/{appointmentId}")
    public Appointment getAppointmentById(@PathVariable int appointmentId) {
        return appointmentService.getAppointmentById(appointmentId);
    }

    // Book an appointment
    @PostMapping(path = "/add")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        System.out.println(appointment);
        return appointmentService.bookAppointment(appointment);
    }

    // Delete an appointment
    @DeleteMapping(path = "/appointments/{appointmentId}")
    public void deleteAppointmentById(@PathVariable int appointmentId) {
        appointmentService.deleteAppointmentById(appointmentId);
    }

    // Get appointments by service
    @GetMapping(path = "/appointments/service/{serviceId}")
    public List<Appointment> getAppointmentsByService(@PathVariable int serviceId) {
        return appointmentService.getAppointmentsByService(serviceId);
    }
}
