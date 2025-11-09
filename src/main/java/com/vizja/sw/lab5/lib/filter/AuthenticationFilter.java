package com.vizja.sw.lab5.lib.filter;

import com.vizja.sw.lab5.lib.http.HttpRequest;
import com.vizja.sw.lab5.lib.http.HttpResponse;
import com.vizja.sw.lab5.lib.security.Authentication;
import com.vizja.sw.lab5.lib.security.SecurityContext;
import com.vizja.sw.lab5.lib.security.SecurityUtil;

import static com.vizja.sw.lab5.lib.http.HttpUtil.AUTHORIZATION;

public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(HttpRequest request, HttpResponse response, FilterChain chain) throws Exception {
        String authHeader = request.getHeader(AUTHORIZATION).orElse(null);

        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            response.setStatus(401, "Unauthorized");
            response.setHeader("WWW-Authenticate", "Basic realm=\"Restricted\"");
            response.getWriter().println("401 Unauthorized");
            return;
        }

        String encodedCredentials = authHeader.substring(6);
        String decodedCredentials;
        
        try {
            decodedCredentials = SecurityUtil.decodeToString(encodedCredentials);
        } catch (Exception e) {
            response.setStatus(401, "Unauthorized");
            response.setHeader("WWW-Authenticate", "Basic realm=\"Restricted\"");
            response.getWriter().println("401 Unauthorized");
            return;
        }

        String[] parts = decodedCredentials.split(":", 2);
        if (parts.length != 2) {
            response.setStatus(401, "Unauthorized");
            response.setHeader("WWW-Authenticate", "Basic realm=\"Restricted\"");
            response.getWriter().println("401 Unauthorized");
            return;
        }

        String username = parts[0];
        String password = parts[1];

        if (isValidCredentials(username, password)) {
            SecurityContext.setAuthentication(new Authentication(username));
            chain.doFilter(request, response);
        } else {
            response.setStatus(401, "Unauthorized");
            response.setHeader("WWW-Authenticate", "Basic realm=\"Restricted\"");
            response.getWriter().println("401 Unauthorized");
        }
    }

    private boolean isValidCredentials(String username, String password) {
        return "admin".equals(username) && "password".equals(password);
    }
}

