package com.vizja.sw.lab5.lib.filter;

import com.vizja.sw.lab5.lib.http.HttpRequest;
import com.vizja.sw.lab5.lib.http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggingFilter implements Filter {
    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void doFilter(HttpRequest request, HttpResponse response, FilterChain chain) throws Exception {
        LocalDateTime requestTime = LocalDateTime.now();
        String timeString = requestTime.format(formatter);
        String method = request.getMethod().toString();
        String path = request.getPath();

        log.info("Request Time: {}", timeString);
        log.info("HTTP Method: {}, Path: {}", method, path);

        chain.doFilter(request, response);

        int statusCode = response.getStatusCode();
        String statusMessage = response.getStatusMessage();
        log.info("Response Status: {} {}", statusCode, statusMessage);
    }
}

