package hospitalManagement.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import hospitalManagement.dto.AppointmentReqDTO;
import hospitalManagement.dto.AppointmentResponseDTO;
import hospitalManagement.entity.Appointment;
import hospitalManagement.entity.Doctor;
import hospitalManagement.entity.Patient;
import hospitalManagement.repository.AppointmentRepository;
import hospitalManagement.repository.DoctorRepository;
import hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {
private final AppointmentRepository appointmentRepository;
private final PatientRepository patientRepository;
private final DoctorRepository docRepository;
private final ModelMapper modelMapper;
public AppointmentResponseDTO saveAppointmentDetails(AppointmentReqDTO dto) {
	Patient patient=patientRepository.findById(dto.getPatient_id()).
			orElseThrow(()-> new EntityNotFoundException("No patient found of id:"+dto.getPatient_id()));
	Doctor doctor=docRepository.findById(dto.getDoctor_id()).
			orElseThrow(()-> new EntityNotFoundException("No Doctor found of id:"+dto.getDoctor_id()));
	Appointment appointment=modelMapper.map(dto, Appointment.class);
	appointment.setDoctor(doctor);
	appointment.setPatient(patient);
	patient.getAppointments().add(appointment);
	appointmentRepository.save(appointment);
	return modelMapper.map(appointment, AppointmentResponseDTO.class);
}
}
