package hospitalManagement.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import hospitalManagement.dto.PatientResponseDTO;
import hospitalManagement.entity.Patient;
import hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {
	private final PatientRepository patientRepository;
	private final ModelMapper modelMapper;
	
	public PatientResponseDTO getPatientByID(Long patientId) {
		Patient patient=patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Patient not found with the ID:"+patientId));
		return modelMapper.map(patient,PatientResponseDTO.class);
	}
	
	public List<PatientResponseDTO> getAllPatients(Integer pageNumber,Integer pageSize){
		return patientRepository.findAllPatients(PageRequest.of(pageNumber, pageSize))
				.stream()
				.map(patient->modelMapper.map(patient,PatientResponseDTO.class))
				.collect(Collectors.toList());
	}
	
	

}
