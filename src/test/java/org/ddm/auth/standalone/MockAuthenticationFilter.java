package org.ddm.organizations.standalone;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Simulates authentication for development purposes.
 */
public class MockAuthenticationFilter extends OncePerRequestFilter {

    private static final String PREFIX = "Bearer demo-token-";

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain chain
    ) throws ServletException, IOException {

        var header = request.getHeader("Authorization");

        if (header == null || !header.startsWith(PREFIX)) {
            unauthorized(response);
            return;
        }

        long userID;

        try {
            userID = Long.parseLong(header.substring(PREFIX.length()));
        } catch (NumberFormatException e) {
            unauthorized(response);
            return;
        }

        if (userID <= 0) {
            unauthorized(response);
            return;
        }

        request.setAttribute("user_id", userID);

        chain.doFilter(request, response);
    }

    private void unauthorized(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("""
            {"status":"error","message":"Unauthorized"}
            """);
    }
}