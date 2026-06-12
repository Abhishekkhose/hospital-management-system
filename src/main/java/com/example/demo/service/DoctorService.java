package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Doctor;
import com.example.demo.repository.DoctorRepository;

@Service
public class DoctorService {
	
	@Autowired
    private DoctorRepository repository;

    public Doctor saveDoctor(Doctor doctor) { return repository.save(doctor); }
    public List<Doctor> getAllDoctors() { return repository.findAll(); }
    public Doctor getDoctorById(Long id) { return repository.findById(id).orElse(null); }

    public Doctor updateDoctor(Long id, Doctor details) {
        Doctor existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(details.getName());
            existing.setSpecialization(details.getSpecialization());
            return repository.save(existing);
        }
        return null;
    }

    public String deleteDoctor(Long id) {
        repository.deleteById(id);
        return "Doctor removed ! " + id;
    }

}
