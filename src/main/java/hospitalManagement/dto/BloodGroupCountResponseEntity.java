package hospitalManagement.dto;

import hospitalManagement.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCountResponseEntity {
	private BloodGroupType bloodGroupType;
	private Long count;
}
