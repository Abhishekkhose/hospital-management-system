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

import com.example.demo.entity.Patient;
import com.example.demo.service.PatientService;

@RestController
@RequestMapping("/patients")
public class PatientController {
	
	@Autowired
    private PatientService service;

    @PostMapping                // 1. Create
    public Patient addPatient(@RequestBody Patient patient) { return service.savePatient(patient); }

    @GetMapping                 // 2. Read All
    public List<Patient> findAllPatients() { return service.getAllPatients(); }

    @GetMapping("/{id}")        // 3. Read by ID
    public Patient findPatientById(@PathVariable Long id) { return service.getPatientById(id); }

    @PutMapping("/{id}")        // 4. Update
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) { return service.updatePatient(id, patient); }

    @DeleteMapping("/{id}")     // 5. Delete
    public String deletePatient(@PathVariable Long id) { return service.deletePatient(id); }

}
