package com.supply365.common.security;

import com.supply365.common.constants.SystemConstant;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Component
public class JwtUtility {
    private final Key key =  Keys.hmacShaKeyFor(SystemConstant.JWT_SECRET_PASSWORD.getBytes());


    private final Long expirationTime = SystemConstant.JWT_EXPIRATION_TIME;

    /**
     * In JWT token what you want to encrypt ?
     * email and the roles that user is having ->
     * email, List<String> roleNames
     * @return
     */
    public String generateJwtToken(String userEmail, List<String> roleNames){
        // Claims -> Infromation which you hide inside the token
        // Information -> JSON
        // {"email" : "test@gmail.com", "roles" : ["brittania_admin", "brittania_security-specialist"]}
        HashMap<String, Object> claims = new HashMap<>();
        claims.put("email", userEmail);
        claims.put("roles", roleNames);
        return Jwts.builder()
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .setIssuedAt(new Date())
                .signWith(key)
                .compact();
    }

}
