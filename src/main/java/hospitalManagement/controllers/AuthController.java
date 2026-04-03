package hospitalManagement.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hospitalManagement.Security.AuthService;
import hospitalManagement.dto.LoginReqDTO;
import hospitalManagement.dto.LoginResponseDTO;
import hospitalManagement.dto.SignUpResponseDTO;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
private final AuthService authService;

@PostMapping("/login")
public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginReqDTO reqDTO){
	return ResponseEntity.ok(authService.login(reqDTO));
}
@PostMapping("/signup")
public ResponseEntity<SignUpResponseDTO> signUp(@RequestBody LoginReqDTO signUpReqDTO){
	return ResponseEntity.ok(authService.signUp(signUpReqDTO));
}
}
