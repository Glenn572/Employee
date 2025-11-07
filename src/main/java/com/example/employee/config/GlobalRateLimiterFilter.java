package com.example.employee.config;


import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import io.github.resilience4j.ratelimiter.RateLimiter;
import jakarta.servlet.*;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class GlobalRateLimiterFilter implements Filter {

    private final RateLimiter rateLimiter;

    public GlobalRateLimiterFilter(RateLimiterRegistry registry){
        this.rateLimiter = registry.rateLimiter("globalLimiter");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        if(rateLimiter.acquirePermission()){
            filterChain.doFilter(servletRequest,servletResponse);
        }else{
            servletResponse.getWriter().write("Too many requests — global rate limit exceeded");
        }

    }
}
