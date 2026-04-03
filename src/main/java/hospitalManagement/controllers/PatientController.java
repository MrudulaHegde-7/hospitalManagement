package hospitalManagement.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hospitalManagement.dto.PatientResponseDTO;
import hospitalManagement.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
private PatientService patientService;

	@GetMapping("/id/{id}")
	private ResponseEntity<PatientResponseDTO> getPatientById(@PathVariable("id")Long patientId){
		return ResponseEntity.ok(patientService.getPatientByID(patientId));
	}
	@GetMapping
	private ResponseEntity<List<PatientResponseDTO>> getAllPatients(){
		return ResponseEntity.ok(patientService.getAllPatients(0, 2));
	}
	

}
