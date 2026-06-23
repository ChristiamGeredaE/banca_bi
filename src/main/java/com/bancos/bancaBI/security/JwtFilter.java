package com.bancos.bancaBI.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserDetailsServiceImpl userDatailsService;


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();
        if (path.startsWith("/comprobante/")|| path.equals("/comprobante/")) {
            filterChain.doFilter(request, response);
            return;
        }
                String autoHeader = request.getHeader("Authorization");
                String token = null;
                String dpi = null;
                //verifica el header
                if (autoHeader != null && autoHeader.startsWith("Bearer ")){
                    token = autoHeader.substring(7);
                    dpi = jwtUtil.extractDpi(token);
                }
                //verifica el token y autenticar
                if (dpi != null && SecurityContextHolder.getContext().getAuthentication()==null){
                    UserDetails userDetails = userDatailsService.loadUserByUsername(dpi);

                    if(jwtUtil.validationToken(token)){
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities()
                                );
                        authToken.setDetails(
                                new WebAuthenticationDetailsSource().buildDetails(request)
                        );
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }
                filterChain.doFilter(request,response);

    }
}
