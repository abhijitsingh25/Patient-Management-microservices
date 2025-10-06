package com.abhijitdevs.patient_management.service;

import com.abhijitdevs.patient_management.dto.PatientRequestDTO;
import com.abhijitdevs.patient_management.dto.PatientResponseDTO;
import com.abhijitdevs.patient_management.mapper.PatientMapper;
import com.abhijitdevs.patient_management.model.Patient;
import com.abhijitdevs.patient_management.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;


    public List<PatientResponseDTO> getPatients(){
        List<Patient> patients = patientRepository.findAll();

        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO){
        Patient newPatient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));

        return PatientMapper.toDTO(newPatient);
    }

}
