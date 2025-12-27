package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MedicalRecord;

public interface MedicalRecordService {
    MedicalRecord saveMedicalRecord(MedicalRecord medicalRecord);
    List<MedicalRecord> getAllMedicalRecords();
    MedicalRecord getMedicalRecordById(Long id);
    MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecord);
    void deleteMedicalRecord(Long id);
    List<MedicalRecord> getMedicalRecordsByPatientId(Long patientId);
}
