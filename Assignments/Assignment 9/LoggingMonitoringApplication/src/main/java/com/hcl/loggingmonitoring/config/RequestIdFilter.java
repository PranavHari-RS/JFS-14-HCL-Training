package com.hcl.loggingmonitoring.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class RequestIdFilter extends OncePerRequestFilter {

    private static final Logger logger =
            LoggerFactory.getLogger(RequestIdFilter.class);

    private static final String REQUEST_ID = "requestId";

    private static final String HEADER_NAME = "X-Correlation-ID";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String requestId = request.getHeader(HEADER_NAME);

        if (requestId == null ||
                !requestId.matches("[a-zA-Z0-9-]{1,64}")) {

            requestId = UUID.randomUUID().toString();
        }

        try {

            MDC.put(REQUEST_ID, requestId);

            response.setHeader(HEADER_NAME, requestId);

            logger.info(
                    "Incoming request: method={}, path={}",
                    request.getMethod(),
                    request.getRequestURI()
            );

            filterChain.doFilter(request, response);

        } finally {

            logger.info(
                    "Request completed: status={}",
                    response.getStatus()
            );

            MDC.remove(REQUEST_ID);
        }
    }
}