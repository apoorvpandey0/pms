package com.pms.patient_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pms.patient_service.dto.PatientResponseDTO;
import com.pms.patient_service.mapper.PatientMapper;
import com.pms.patient_service.repository.PatientRepository;

@Service
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(PatientMapper::toPatientResponseDTO)
                .toList();
    }
}
