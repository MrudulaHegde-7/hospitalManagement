package hospitalManagement.Security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import hospitalManagement.entity.User;
import hospitalManagement.type.AuthProviderType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class AuthUtil {
	@Value("${jwt.secretKey}")
	private String jwtSecretKey;
	
	private SecretKey getSecretKey() {
		return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
	}
	public String generateAcessToken(User user) {
		return Jwts.builder()
				.subject(user.getUsername())
				.claim("userId", user.getId().toString())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000*60*10))
				.signWith(getSecretKey())
				.compact();
	}
	public String getUserNameFromToken(String token) {
		Claims claims=Jwts.parser()
		.verifyWith(getSecretKey())
		.build()
		.parseSignedClaims(token)
		.getPayload();
		return claims.getSubject();
	}
	public AuthProviderType getTypeFromRegId( String regId) {
		return switch(regId.toLowerCase()){
		case "google" -> AuthProviderType.GOOGLE;
		case "twitter"-> AuthProviderType.TWITTER;
		case "github" -> AuthProviderType.GITHUB;
		case "email" -> AuthProviderType.EMAIL;
		default -> throw new IllegalArgumentException("unsupported OAuth type");
		};
	}
	public void getProviderIdFromOAuthUser(String regId, OAuth2User user) {
		String providerId= switch(regId.toLowerCase()) {
		case "google" -> user.getAttribute("sub");
		case "github" -> user.getAttribute("id").toString();
		default -> {
			log.error("unsupported OAuth type:{}",regId);
			throw new IllegalArgumentException("unsupported OAuth type");
		}
		};
		
	}
}
