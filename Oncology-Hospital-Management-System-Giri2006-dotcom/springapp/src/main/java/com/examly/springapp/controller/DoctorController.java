package com.examly.springapp.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController 
{
    @Autowired
    private DoctorService doctorService;
    @PostMapping(value = {"","/"})
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor)
    {
        if(doctor == null || doctor.getName() == null)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Doctor savedDoctor = doctorService.saveDoctor(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDoctor);
    }

    @GetMapping(value = {"","/"})
    public ResponseEntity<List<Doctor>> getAllDoctors()
    {
        List<Doctor> doctors = doctorService.getAllDoctors();
        if(doctors.isEmpty())
        {
            return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(doctors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id)
    {
        Doctor doctor = doctorService.getDoctorById(id);
        if(doctor == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(doctor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor)
    {
        if(doctor == null)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id)
    {
        doctorService.deleteDoctor(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Doctor>> getDoctorsWithPagination(@PathVariable int pageNumber, @PathVariable int pageSize)
    {
        Page<Doctor> doctors = doctorService.getDoctorsWithPagination(pageNumber, pageSize);
        return ResponseEntity.ok(doctors);
    }

}
