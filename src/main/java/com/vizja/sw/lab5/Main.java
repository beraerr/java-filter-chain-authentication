package com.vizja.sw.lab5;

import com.vizja.sw.lab5.lib.FrontController;
import com.vizja.sw.lab5.lib.Server;
import com.vizja.sw.lab5.lib.filter.AuthenticationFilter;
import com.vizja.sw.lab5.lib.filter.FilterChain;
import com.vizja.sw.lab5.lib.filter.LoggingFilter;

public class Main {
    public static void main(String[] args) {
        var filters = FilterChain.builder()
                .addFilter(new LoggingFilter())
                .addFilter(new AuthenticationFilter())
                .build();

        FrontController.registerFilterChain(filters);
        FrontController.addRoute("/test", new TestController());

        try (var server = new Server()) {
            server.start(8080);
        }
    }
}