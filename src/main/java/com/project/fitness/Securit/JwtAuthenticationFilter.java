package com.project.fitness.Securit;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

//    @Autowired
//    UserDetailsService userDetailsService;



    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println("AuthTokenFilter Called");
        System.out.println("Inside Filter");


        try{
            String jwt = parseJwt(request);
            System.out.println("JWT : "+jwt );
            if(jwt!=null && jwtUtils.validateJwtToken(jwt)){
                String userId =jwtUtils.getUserIdFromToken(jwt);
                System.out.println("Username : "+userId);
                // UserDetails userDetails=  userDetailsService.loadUserByUsername(username);
                Claims claims = jwtUtils.getAllClaims(jwt);
                System.out.println("Claims = " + claims);

                List<String> roles = claims.get("roles",List.class);
                System.out.println(roles);
                List<GrantedAuthority> authorities=List.of();
                if(roles!=null){
                    authorities = roles.stream().map(role->(GrantedAuthority) new SimpleGrantedAuthority(role)).toList();
                    System.out.println("4. Authorities = " + authorities);
                }
                UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(userId,null,authorities);
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("8. Authentication Set");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        filterChain.doFilter(request,response);
    }

    private String parseJwt(HttpServletRequest request){
        String authHeader = request.getHeader("Authorization");
        System.out.println("Authorization Header = " + authHeader);

        String jwt = jwtUtils.getJwtFromHeader(request);

        return jwt;

    }
}
