package hospitalManagement.Security;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import hospitalManagement.dto.LoginReqDTO;
import hospitalManagement.dto.LoginResponseDTO;
import hospitalManagement.dto.SignUpResponseDTO;
import hospitalManagement.entity.User;
import hospitalManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class AuthService {
private final AuthenticationManager authenticationManager;
private final AuthUtil authUtil;
private final UserRepository userRepository;
private final PasswordEncoder passwordEncoder;
	public LoginResponseDTO login(LoginReqDTO reqDTO) {
	Authentication auth = authenticationManager.authenticate(
			new UsernamePasswordAuthenticationToken(reqDTO.getUserName(), reqDTO.getPassword()));
	User user=(User) auth.getPrincipal();
	String token=authUtil.generateAcessToken(user);
	return new LoginResponseDTO(token,user.getId());
	
	}
	public SignUpResponseDTO signUp(LoginReqDTO signUpReqDTO) {
		User user=userRepository.findByuserName(signUpReqDTO.getUserName()).orElse(null);
		if(user!=null) {
			throw new IllegalArgumentException("user already exist");
		}
		 user=userRepository.save(User.builder()
				.userName(signUpReqDTO.getUserName())
				.password(passwordEncoder.encode(signUpReqDTO.getPassword()))
				.build());
				
				
 		return new SignUpResponseDTO(user.getId(),user.getUsername());
	}
	public ResponseEntity<LoginResponseDTO> handleOAuth2LoginRequest(String regId, OAuth2User user) {
		//get providerid,type
		//store them with the user
		//if the user has an account,login else signup n login
		return null;
	}

}
