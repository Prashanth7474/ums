package com.ums.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    private final long expirationMs = 86400000; // 1 day

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // 🔐 Universal build method
    private String buildToken(String subject, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ Admin token
    public String generateTokenForAdmin(Long id, String email, String role, String position) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", id);
        claims.put("role", role);
        claims.put("position", position);
        claims.put("authorities", List.of("ROLE_ADMIN"));
        return buildToken(email, claims);
    }

    // ✅ SuperAdmin token
    public String generateTokenForSuperAdmin(String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("authorities", List.of("ROLE_ADMIN"));
        return buildToken(email, claims);
    }

    // ✅ HOD token
    public String generateTokenForHOD(String email, String position, String departmentId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("position", position);
        claims.put("department_id", departmentId);
        claims.put("authorities", List.of("ROLE_USER"));
        return buildToken(email, claims);
    }

    // ✅ Faculty token
    public String generateTokenForFaculty(String email, String role, String facultyId, String department) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("faculty_id", facultyId);
        claims.put("department", department);
        claims.put("authorities", List.of("ROLE_USER"));
        return buildToken(email, claims);
    }

    // ✅ Non-Faculty token
    public String generateTokenForNonFaculty(String email, String role, String department, String designation, String nonFacultyId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("department", department);
        claims.put("designation", designation);
        claims.put("non_faculty_id", nonFacultyId);
        claims.put("authorities", List.of("ROLE_USER"));
        return buildToken(email, claims);
    }

    // ✅ Student token
    public String generateTokenForStudent(String rollNo, String name, String program, String branch, String sem) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("rollNo", rollNo);
        claims.put("name", name);
        claims.put("program", program);
        claims.put("branch", branch);
        claims.put("sem", sem);
        claims.put("authorities", List.of("ROLE_USER"));
        return buildToken(rollNo, claims);
    }

    // 🔍 Claim extractors
    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    public List<String> extractAuthorities(String token) {
        return extractAllClaims(token).get("authorities", List.class);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        return claimsResolver.apply(extractAllClaims(token));
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ⏰ Expiry check
    public Boolean isTokenExpired(String token) {
        final Date expiration = extractAllClaims(token).getExpiration();
        return expiration.before(new Date());
    }

    // ✅ Token validation
    public boolean validateToken(String token) {
        try {
            Claims claims = extractAllClaims(token);
            System.out.println("✅ Validating token, Claims: " + claims);
            return !isTokenExpired(token);
        } catch (Exception e) {
            System.out.println("❌ Token validation error: " + e.getMessage());
            return false;
        }
    }
}
