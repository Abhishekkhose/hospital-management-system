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

import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
	
	@Autowired
    private DoctorService service;

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) { return service.saveDoctor(doctor); }

    @GetMapping
    public List<Doctor> findAllDoctors() { return service.getAllDoctors(); }

    @GetMapping("/{id}")
    public Doctor findDoctorById(@PathVariable Long id) { return service.getDoctorById(id); }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) { return service.updateDoctor(id, doctor); }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) { return service.deleteDoctor(id); }

}
