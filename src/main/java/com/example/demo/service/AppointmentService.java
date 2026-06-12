package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Appointment;
import com.example.demo.repository.AppointmentRepository;

@Service
public class AppointmentService {
	
	@Autowired
    private AppointmentRepository repository;

    public Appointment saveAppointment(Appointment app) { return repository.save(app); }
    public List<Appointment> getAllAppointments() { return repository.findAll(); }
    public Appointment getAppointmentById(Long id) { return repository.findById(id).orElse(null); }

    public Appointment updateAppointment(Long id, Appointment details) {
        Appointment existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setAppointmentDate(details.getAppointmentDate());
            existing.setStatus(details.getStatus());
            return repository.save(existing);
        }
        return null;
    }

    public String deleteAppointment(Long id) {
        repository.deleteById(id);
        return "Appointment cancelled ! " + id;
    }

}
