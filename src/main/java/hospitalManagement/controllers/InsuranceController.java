package hospitalManagement.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hospitalManagement.dto.InsuranceRequestDTO;
import hospitalManagement.entity.Insurance;
import hospitalManagement.service.InsuranceService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/insurance")
@RequiredArgsConstructor
public class InsuranceController {
	private final InsuranceService insuranceService;

	@PostMapping
	public ResponseEntity<Insurance> saveInsuranceDetails(@RequestBody InsuranceRequestDTO dto) {
		return ResponseEntity.ok(insuranceService.saveInsuranceDetails(dto));

	}
}
