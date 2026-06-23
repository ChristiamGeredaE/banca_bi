package com.bancos.bancaBI.auth;

import com.bancos.bancaBI.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/api/auth")
@CrossOrigin (origins = "http://localhost:5173")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
//CREACION DE LA API PARA LOGUEARSE , SERA PUBLICA
    @PostMapping("/login")
    public ResponseEntity<?>login (@RequestBody AuthRequest request){
        //Ver
        // ifica las credenciales del cliente
        Authentication auth= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getDpi(),
                        request.getPassword()
                )
        );
        //Obtiene el resultado
        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        //EXTRAE EL ROL
        String role = userDetails.getAuthorities()
                .stream()
                .findFirst()
                .map(a->a.getAuthority())
                .orElse("ROLE_CLIENTE");
        //GENERA EL TOKEN
        String token = jwtUtil.generatedToken(
                userDetails.getUsername(),
                role
        );
        //RETORNA RESPUESTA
        return ResponseEntity.ok(
                new AuthResponse(
                        token,
                        userDetails.getUsername(),
                        role
        )
        );

    }
}
