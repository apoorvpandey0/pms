package com.pms.patient_service.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.pms.patient_service.dto.PatientRequestDTO;
import com.pms.patient_service.dto.PatientResponseDTO;
import com.pms.patient_service.dto.PatientUpdateDTO;
import com.pms.patient_service.exception.EmailAlreadyExistsException;
import com.pms.patient_service.exception.ResourceNotFound;
import com.pms.patient_service.mapper.PatientMapper;
import com.pms.patient_service.model.Patient;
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

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        if (patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "A patient with this email already exists: " + patientRequestDTO.getEmail());
        }
        Patient patient = PatientMapper.toPatient(patientRequestDTO);
        Patient savedPatient = patientRepository.save(patient);
        return PatientMapper.toPatientResponseDTO(savedPatient);
    }

    public PatientResponseDTO updatePatient(UUID patientId, PatientUpdateDTO patientUpdateDTO) {
        Patient existingPatient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFound("Patient not found with ID: " + patientId));
    
        existingPatient.setName(patientUpdateDTO.getName());
        existingPatient.setAddress(patientUpdateDTO.getAddress());
        existingPatient.setDateOfBirth(LocalDate.parse(patientUpdateDTO.getDateOfBirth()));

        Patient savedPatient = patientRepository.save(existingPatient);
        return PatientMapper.toPatientResponseDTO(savedPatient);
    }

    public String deletePatient(UUID patientId) {
        if (!patientRepository.existsById(patientId)) {
            throw new ResourceNotFound("Patient not found with ID: " + patientId);
        }
        patientRepository.deleteById(patientId);
        return "Patient deleted " + patientId + " successfully";
    }
    public PatientResponseDTO getPatientById(UUID patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFound("Patient not found with ID: " + patientId));
        return PatientMapper.toPatientResponseDTO(patient);
    }
}