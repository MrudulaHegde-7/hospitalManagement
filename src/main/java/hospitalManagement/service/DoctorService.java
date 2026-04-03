package hospitalManagement.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import hospitalManagement.dto.DoctorResponseDTO;
import hospitalManagement.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorService {
private final DoctorRepository DocRepo;
private final ModelMapper modelMapper;
 public List<DoctorResponseDTO> getAllDoctors(){
	 return DocRepo.findAll().stream()
			 .map(doctor->modelMapper.map(doctor, DoctorResponseDTO.class))
			 .collect(Collectors.toList());
 }
}
