package com.demo.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.demo.entity.User;
import com.demo.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class JWTAuthFilter extends OncePerRequestFilter {

	private final UserRepository userRepository;
	private final AuthUtil authUtil;
	private final HandlerExceptionResolver handlerExceptionResolver;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			log.info("incoming requests: {}", request.getRequestURI());

			final String requestTokenHeader = request.getHeader("Authorization");
			if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer")) {
				filterChain.doFilter(request, response);
				return;
			}
			
			String token = requestTokenHeader.split("Bearer ")[1];
			String username = authUtil.getUsername(token);
			
			if(username != null || SecurityContextHolder.getContext().getAuthentication() == null) {
				User user = userRepository.findByUsername(username).orElse(null);
				if(user == null) {
					throw new IllegalArgumentException("User Details not found for username ::"+username);
				}
				
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
				filterChain.doFilter(request, response);
			}
		} catch (Exception e) {
			handlerExceptionResolver.resolveException(request, response, null, e);
		}
	}

}
