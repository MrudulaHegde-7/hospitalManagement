package hospitalManagement.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import hospitalManagement.dto.InsuranceRequestDTO;
import hospitalManagement.entity.Insurance;
import hospitalManagement.entity.Patient;
import hospitalManagement.repository.InsuranceRepository;
import hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsuranceService {
private final InsuranceRepository insuranceRepository;
private final PatientRepository patientRepository;
private final ModelMapper modelMapper;
public Insurance saveInsuranceDetails(InsuranceRequestDTO dto) {
	Patient patient=patientRepository.findById(dto.getPatient_id()).
			orElseThrow(()->new EntityNotFoundException("No patient found of id:"+dto.getPatient_id()));
	Insurance insurance=modelMapper.map(dto,Insurance.class);
	 insurance.setPatient(patient);
	 patient.setInsurance(insurance);
	 return insuranceRepository.save(insurance);
	 
}


}
