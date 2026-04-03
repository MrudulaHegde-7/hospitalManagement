package hospitalManagement.errors;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class APIErrors {
private LocalDateTime timestamp;
private String error;
private HttpStatus status;
private APIErrors() {
	this.timestamp=LocalDateTime.now();
}
public APIErrors(String error, HttpStatus status) {
	this();
	this.error = error;
	this.status = status;
}

}
