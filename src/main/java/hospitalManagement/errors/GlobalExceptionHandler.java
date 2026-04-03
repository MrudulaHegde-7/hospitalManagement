package hospitalManagement.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.JwtException;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(UsernameNotFoundException.class)
public ResponseEntity<APIErrors> handleUserNotFoundException(UsernameNotFoundException uNotFound){
	APIErrors apiError=new APIErrors(uNotFound.getMessage(), HttpStatus.NOT_FOUND);
	return new ResponseEntity<APIErrors>(apiError,apiError.getStatus());
}
@ExceptionHandler(JwtException.class)
public ResponseEntity<APIErrors> handleJwtException(JwtException ex){
	APIErrors apiError=new APIErrors("Invalid jwt token: "+ex.getMessage(), HttpStatus.UNAUTHORIZED);
	return new ResponseEntity<APIErrors>(apiError,apiError.getStatus());
}
}

