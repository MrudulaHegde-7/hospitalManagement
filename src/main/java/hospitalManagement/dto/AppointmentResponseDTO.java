package hospitalManagement.dto;

import java.time.LocalDateTime;

import lombok.Data;
@Data
public class AppointmentResponseDTO {
	private Long id;
    private LocalDateTime appointmentTime;
    private String reason;
    private DoctorResponseDTO doctor;
}
