package org.ddm.organizations.standalone;

import org.ddm.organizations.config.OrganizationsConfiguration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Import;

/**
 * Runs the organizations module as a standalone application.
 */
@SpringBootConfiguration
@EnableAutoConfiguration
@Import({
    OrganizationsConfiguration.class,
    StandaloneConfiguration.class
})
public class OrganizationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrganizationsApplication.class, args);
    }
}