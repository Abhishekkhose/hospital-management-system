package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Patient;
import com.example.demo.repository.PatientRepository;

@Service
public class PatientService {
	
	@Autowired
    private PatientRepository repository;

    public Patient savePatient(Patient patient) { return repository.save(patient); }
    public List<Patient> getAllPatients() { return repository.findAll(); }
    public Patient getPatientById(Long id) { return repository.findById(id).orElse(null); }
    
    public Patient updatePatient(Long id, Patient details) {
        Patient existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(details.getName());
            existing.setAge(details.getAge());
            existing.setAilment(details.getAilment());
            return repository.save(existing);
        }
        return null;
    }

    public String deletePatient(Long id) {
        repository.deleteById(id);
        return "Patient removed !! " + id;
    }

}
