package hospitalManagement.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hospitalManagement.dto.DoctorResponseDTO;
import hospitalManagement.service.DoctorService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/public/doctor")
@RequiredArgsConstructor
public class DoctorController {
	private final DoctorService docService;

	@GetMapping
	public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors() {
		return ResponseEntity.ok(docService.getAllDoctors());
	}
}
