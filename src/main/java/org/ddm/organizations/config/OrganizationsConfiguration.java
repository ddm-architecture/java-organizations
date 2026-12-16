package org.ddm.organizations.config;

import org.ddm.organizations.api.controllers.OrganizationsController;
import org.ddm.organizations.api.repositories.OrganizationsRepository;
import org.ddm.organizations.api.services.OrganizationsService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Configures the organizations module and its dependencies.
 */
@Configuration(proxyBeanMethods = false)
public class OrganizationsConfiguration {

    @Bean
    public OrganizationsRepository organizationsRepository(JdbcTemplate db) {
        return new OrganizationsRepository(db);
    }

    @Bean
    public OrganizationsService organizationsService(
        OrganizationsRepository repository
    ) {
        return new OrganizationsService(repository);
    }

    @Bean
    public OrganizationsController organizationsController(
        OrganizationsService service
    ) {
        return new OrganizationsController(service);
    }
}