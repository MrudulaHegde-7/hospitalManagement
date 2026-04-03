package hospitalManagement.dto;

import java.time.LocalDate;

import hospitalManagement.entity.Patient;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InsuranceRequestDTO {
	private Long id;
	private String policyNumber;
	private String provider;
	private LocalDate validUntil;
	private Long patient_id;

}
