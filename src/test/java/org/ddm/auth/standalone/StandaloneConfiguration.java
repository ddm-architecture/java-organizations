package org.ddm.organizations.standalone;

import org.ddm.shared.filters.RequestLoggingFilter;
import org.ddm.shared.handlers.GlobalExceptionHandler;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Configures shared infrastructure for standalone execution.
 */
@Configuration(proxyBeanMethods = false)
@Import(GlobalExceptionHandler.class)
public class StandaloneConfiguration {

    @Bean
    public FilterRegistrationBean<RequestLoggingFilter> requestLoggingFilter() {
        var registration = new FilterRegistrationBean<RequestLoggingFilter>();
        registration.setFilter(new RequestLoggingFilter());
        registration.setOrder(1);
        return registration;
    }

    @Bean
    public FilterRegistrationBean<MockAuthenticationFilter> authenticationFilter() {
        var registration = new FilterRegistrationBean<MockAuthenticationFilter>();
        registration.setFilter(new MockAuthenticationFilter());
        registration.addUrlPatterns("/api/organizations", "/api/organizations/*");
        registration.setOrder(2);
        return registration;
    }
}