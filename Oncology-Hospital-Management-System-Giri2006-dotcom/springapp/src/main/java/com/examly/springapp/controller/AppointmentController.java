package com.examly.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Appointment;
import com.examly.springapp.model.Patient;
import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.AppointmentService;
import com.examly.springapp.service.PatientService;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;
    
    @PostMapping
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        // Fetch the patient entity if only ID is provided
        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            Patient patient = patientService.getPatientById(appointment.getPatient().getId());
            if (patient == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            appointment.setPatient(patient);
        }
        
        // Fetch the doctor entity if only ID is provided
        if (appointment.getDoctor() != null && appointment.getDoctor().getId() != null) {
            Doctor doctor = doctorService.getDoctorById(appointment.getDoctor().getId());
            if (doctor == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            appointment.setDoctor(doctor);
        }
        
        Appointment savedAppointment = appointmentService.saveAppointment(appointment);
        return new ResponseEntity<>(savedAppointment, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        if (appointments.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment != null) {
            return new ResponseEntity<>(appointment, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        // Fetch the patient entity if only ID is provided
        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            Patient patient = patientService.getPatientById(appointment.getPatient().getId());
            if (patient == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            appointment.setPatient(patient);
        }
        
        // Fetch the doctor entity if only ID is provided
        if (appointment.getDoctor() != null && appointment.getDoctor().getId() != null) {
            Doctor doctor = doctorService.getDoctorById(appointment.getDoctor().getId());
            if (doctor == null) {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            appointment.setDoctor(doctor);
        }
        
        Appointment updatedAppointment = appointmentService.updateAppointment(id, appointment);
        if (updatedAppointment != null) {
            return new ResponseEntity<>(updatedAppointment, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Appointment>> getAppointmentsByStatus(@PathVariable String status) {
        List<Appointment> appointments = appointmentService.getAppointmentsByStatus(status);
        if (appointments.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
}
