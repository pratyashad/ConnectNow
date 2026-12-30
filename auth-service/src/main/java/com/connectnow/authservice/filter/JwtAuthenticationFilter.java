package com.connectnow.authservice.filter;

import com.connectnow.authservice.entity.AuthUser;
import com.connectnow.authservice.repository.AuthRepository;
import com.connectnow.authservice.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final AuthRepository authRepository;

    public JwtAuthenticationFilter(JwtService jwtService, AuthRepository authRepository) {
        this.jwtService = jwtService;
        this.authRepository = authRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,//access incoming req, with headers
                                    HttpServletResponse response,//to work on the passing on response
                                    FilterChain filterChain) throws ServletException, IOException {

        final String authHeader= request.getHeader("Authorization");

        //Not valid Authorization header-> pass to next Filter chain
        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }
        try {
            //eliminate 'Bearer '- get the token
            String jwtToken = authHeader.substring(7);

            final String username = jwtService.extractUsername(jwtToken);

            AuthUser user = authRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found."));

            //same user's token & user is enabled
            if (jwtService.isTokenValid(jwtToken, user) && user.isEnabled()) {
                //user should not already be authenticated-> Spring keeps track
                if (SecurityContextHolder.getContext().getAuthentication() == null) {

                    //Establish authentication
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    user,
                                    null,
                                    List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                            );

                    //build the authentication obj with the remaining details from req
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    //update Spring security-> authentication done
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    System.out.println("Authenticated user: " + username);
                    System.out.println("Authorities: " + authentication.getAuthorities());
                }
            }
        }catch(JwtException | IllegalArgumentException | UsernameNotFoundException ex){
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request,response);
    }


}
