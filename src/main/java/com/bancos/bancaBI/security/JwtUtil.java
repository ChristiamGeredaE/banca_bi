package com.bancos.bancaBI.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.persistence.GeneratedValue;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    //clave de la firma del token
    private final String Secret_Key = "bancoGT2024SecretKeyMuyLargaParaQueSeaSegura123456";
    //Tiempo de expiracion del token;
    private final long Expiration =1000*60*60*24;
    //Generated Clave del token

    private SecretKey getSigningKey(){
        return Keys.hmacShaKeyFor(Secret_Key.getBytes());
    }


    //Generar el token
    public  String generatedToken(String dpi,String role){
        return Jwts.builder()
                .subject(dpi)
                .claim("roles",List.of(role))
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+Expiration))
                .signWith(getSigningKey())
                .compact();
    }
    //Extraccion de los claims del token
    private Claims extracClaims (String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    //Extraccion el dpi del token
    public String extractDpi (String token){
        return extracClaims(token).getSubject();
    }
    //Extracion del token rol
    public String extractRole (String token){
        return extracClaims(token).get("role",String.class);
    }
    //Verfica si el token existe
    public boolean istokentExpire (String token) {
        return extracClaims(token).getExpiration().before(new Date());

    }
    //validacion del token
    public boolean validationToken(String token) {
        try{
            extracClaims(token);
            return !istokentExpire(token);


        }catch (Exception e){
            return false;
        }

    }

}



