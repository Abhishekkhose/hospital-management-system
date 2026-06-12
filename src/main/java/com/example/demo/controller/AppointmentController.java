package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Appointment;
import com.example.demo.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
	
	@Autowired
    private AppointmentService service;

    @PostMapping
    public Appointment addAppointment(@RequestBody Appointment appointment) { return service.saveAppointment(appointment); }

    @GetMapping
    public List<Appointment> findAllAppointments() { return service.getAllAppointments(); }

    @GetMapping("/{id}")
    public Appointment findAppointmentById(@PathVariable Long id) { return service.getAppointmentById(id); }

    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) { return service.updateAppointment(id, appointment); }

    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) { return service.deleteAppointment(id); }

}
