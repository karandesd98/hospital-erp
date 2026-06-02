package com.sk.HopitalErp.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sk.HopitalErp.Entities.Patient;
import com.sk.HopitalErp.myDataCollection.PatientStore;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class HomeController {

	@GetMapping("/welcome.json")
	public String getWelcomeMsg() {
		return "welcome to rest end point development sachin";
	}
	
	
	@PostMapping("/addNewPatient.json")
	public String addNewPatient(@RequestBody @Valid Patient p) {
		
		if(p.getP_id() == null) {
		Integer maxId =	PatientStore.getMaxId();
		p.setP_id(maxId+1);
		}
		
		PatientStore.patientList.add(p);
		return "patient added successfully";
	}
	
	
	@GetMapping("/getAllPatients.json")
	public List<Patient> getAllPatients() {
		return PatientStore.patientList;
	}
	
	@GetMapping("/getAllPatientById.json/{patientId}")
	public ResponseEntity<?>  getPationtById(@PathVariable Integer patientId) {
		
		Patient p =	PatientStore.getPatientById(patientId);
		
		if(p!=null) {
			return ResponseEntity.ok(p);
		}else {
			return ResponseEntity
					.status(HttpStatus.NOT_FOUND)
					.body("Patient with id " + patientId + " is not found");
		}
	}
	
	
	
	@DeleteMapping("/deletePatient/{patientId}")
	public ResponseEntity<?> deletePertiCularePatient(@PathVariable Integer patientId){
		
		Boolean isDeleted =	PatientStore.deletePatientById(patientId);
		
		if(isDeleted) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body("Patient deleted successfully");
		}else {
			return ResponseEntity
					.status(HttpStatus.NOT_FOUND)
					.body("Patient with id " + patientId + " is not found to delete");
		}
		
	}
	
	
	@PutMapping("/updatePatientDetails/{patientId}")
	public ResponseEntity<?> updatePatientDetails(@PathVariable Integer patientId, @RequestBody Patient p ){
		
		Patient updatedPatient = PatientStore.updatePatient(patientId, p);
		
		if(updatedPatient!=null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body("Patient updated successfully");
		}else {
			return ResponseEntity
					.status(HttpStatus.NOT_FOUND)
					.body("Patient with id " + patientId + " is not found to update");
		}
		
	
	}
	
	
	
}
