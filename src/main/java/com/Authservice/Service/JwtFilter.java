package com.Authservice.Service;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

        private JWTService jwtService;
        private CustomerUserDetailsService customerUserDetailsService;

    public JwtFilter(JWTService jwtService, CustomerUserDetailsService customerUserDetailsService) {
        this.jwtService = jwtService;
        this.customerUserDetailsService = customerUserDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
          String authHeader= request.getHeader("Authorization");
          if(authHeader!=null && authHeader.startsWith("Bearer ")){
              String jwt=authHeader.substring(7);
              String username=jwtService.validatetoken(jwt);

              if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                  var userDetails= customerUserDetailsService.loadUserByUsername(username);
                  var authtoken=new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
                  authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                  SecurityContextHolder.getContext().setAuthentication(authtoken);
              }
          }
          filterChain.doFilter(request,response);


    }
}
