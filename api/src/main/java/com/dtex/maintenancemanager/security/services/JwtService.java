package com.dtex.maintenancemanager.security.services;

import java.security.Key;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.dtex.maintenancemanager.repositories.TenantRepository;
import com.dtex.maintenancemanager.repositories.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class JwtService {
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private TenantRepository tenantRepo;

	private final Key key = generateSigningKey();
	private final int tokenDuration = 600000; // 10 minutes

	private final Key generateSigningKey() {
		return Keys.secretKeyFor(SignatureAlgorithm.HS256);
	}

	private final Date getDate(int offset) {
		return new Date(System.currentTimeMillis() + offset);
	}

	public String generateToken(String username) {
		String token = null;

		try {
			Collection<String> roles = userRepo.findUserRolesByUsername(username);
			String stringifiedRoles = Arrays.toString(roles.toArray());
			UUID tenantId = tenantRepo.findUserTenantByUsername(username).orElseThrow();

			token = Jwts.builder().setIssuer("MaintenanceManagerAPI").setSubject(username)
					.claim("roles", stringifiedRoles).claim("tenantId", tenantId).setIssuedAt(getDate(0))
					.setExpiration(getDate(tokenDuration)).signWith(key).compact();
		} catch (Exception e) {
			log.error("Could not generate token: {}", e);
		}

		return token;
	}

	private final Claims extractAllClaims(String token) {
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
	}

	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
	}

	public List<String> extractUserRoles(String token) {
		String stringifiedRoles = (String) extractAllClaims(token).get("roles");
		String[] roles = stringifiedRoles.substring(1, stringifiedRoles.length() - 1).split(",");
		return Arrays.asList(roles);
	}

	public UUID extractTenantId(String token) {
		return UUID.fromString(extractAllClaims(token).get("tenantId").toString());
	}

	public Date extractExpiration(String token) {
		return extractAllClaims(token).getExpiration();
	}

	private Boolean isTokenExpired(String token) {
		return extractExpiration(token).before(getDate(0));
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
}
