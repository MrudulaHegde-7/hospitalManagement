package hospitalManagement.dto;

import java.time.LocalDate;

import hospitalManagement.type.BloodGroupType;
import lombok.Data;
@Data
public class PatientResponseDTO {
private Long id;
private String name;
private LocalDate DOB;
private String gender;
private BloodGroupType bloodGroup;

}

