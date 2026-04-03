package hospitalManagement.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hospitalManagement.dto.AppointmentReqDTO;
import hospitalManagement.dto.AppointmentResponseDTO;
import hospitalManagement.service.AppointmentService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/appointment")
@RequiredArgsConstructor
public class AppointmentController {
private final AppointmentService appointmentService;
 @PostMapping
 public ResponseEntity<AppointmentResponseDTO> saveAppointmentDetails(@RequestBody AppointmentReqDTO dto){
	 return ResponseEntity.ok(appointmentService.saveAppointmentDetails(dto));
 }
 
 
}
