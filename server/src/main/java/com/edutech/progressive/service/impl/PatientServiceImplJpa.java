package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Patient;
import com.edutech.progressive.repository.PatientRepository;
import com.edutech.progressive.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class PatientServiceImplJpa implements PatientService {

    PatientRepository patientRepository;

	@Autowired
    public PatientServiceImplJpa(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public List<Patient> getAllPatients() throws Exception {
        System.out.println("*********"+patientRepository.findAll());
        return patientRepository.findAll();
      //  return null;
    }

    @Override
    public Integer addPatient(Patient patient) throws Exception {

        return patientRepository.save(patient).getPatientId();
    }

    @Override
    public List<Patient> getAllPatientSortedByName() throws Exception {
        List<Patient> patientList = patientRepository.findAll();
        patientList.sort(Comparator.comparing(Patient::getFullName));
        return patientList;
    }

    @Override
    public void updatePatient(Patient patient) throws Exception {
        patientRepository.save(patient);
    }

    @Override
    public void deletePatient(int patientId) throws Exception {
        patientRepository.deleteById(patientId);
    }

    @Override
    public Patient getPatientById(int patientId) throws Exception {
        return patientRepository.findByPatientId(patientId);
    }
}