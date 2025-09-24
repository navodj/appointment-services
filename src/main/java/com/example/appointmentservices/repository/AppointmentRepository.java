package com.example.appointmentservices.repository;

import com.example.appointmentservices.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    List<Appointment> findByServiceId(Integer serviceId);
}

