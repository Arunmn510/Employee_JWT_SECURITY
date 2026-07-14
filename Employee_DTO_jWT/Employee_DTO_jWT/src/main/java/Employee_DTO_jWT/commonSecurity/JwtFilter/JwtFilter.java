package Employee_DTO_jWT.commonSecurity.JwtFilter;

import Employee_DTO_jWT.commonSecurity.JwtUtil.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected boolean shouldNotFilter(
            HttpServletRequest request) {

        String path =
                request.getServletPath();

        return path.equals("/auth/register")
                || path.equals("/auth/login");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        String auth =
                request.getHeader(
                        "Authorization");

        if (auth != null &&
                auth.startsWith("Bearer ")) {

            String token =
                    auth.substring(7);

            if (jwtUtil.validate(token)) {

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(

                                new UsernamePasswordAuthenticationToken(
                                        jwtUtil.extractUser(token),
                                        null,
                                        Collections.emptyList()
                                )
                        );
            }
        }

        chain.doFilter(
                request,
                response
        );
    }
}

//package Employee_DTO_jWT.commonSecurity.JwtFilter;
//
//import Employee_DTO_jWT.commonSecurity.JwtUtil.JwtUtil;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Collections;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter {
//
//    private final JwtUtil jwtUtil;
//
//    public JwtFilter(JwtUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
//    @Override
//    protected boolean shouldNotFilter( HttpServletRequest request) {
//
//        String path = request.getServletPath();
//
//        return path.equals("/auth/register") || path.equals("/auth/login");
//    }
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain chain)
//            throws ServletException, IOException {
//
//        String auth = request.getHeader("Authorization");
//
//        if (auth != null && auth.startsWith("Bearer ")) {
//
//            String token =auth.substring(7);
//
//            if (jwtUtil.validate(token)) {
//
//                SecurityContextHolder
//                        .getContext()
//                        .setAuthentication(
//
//                                new UsernamePasswordAuthenticationToken(
//                                        jwtUtil.extractUser(token),null,
//                                        Collections.emptyList()));
//            }
//        }
//
//        chain.doFilter(     request,response);
//    }
//}