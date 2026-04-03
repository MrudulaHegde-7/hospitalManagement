package hospitalManagement.dto;

import java.time.LocalDateTime;

import lombok.*;
@Getter
@Setter
public class AppointmentReqDTO {
	private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private Long doctor_id;
    private Long patient_id;
}
