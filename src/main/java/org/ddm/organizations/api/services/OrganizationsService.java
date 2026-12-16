package org.ddm.organizations.api.services;

import java.util.List;

import org.ddm.organizations.api.repositories.OrganizationsRepository;
import org.ddm.organizations.api.schemas.OrganizationResponse;

/**
 * Provides organization operations.
 */
public class OrganizationsService {

    private final OrganizationsRepository repository;

    public OrganizationsService(OrganizationsRepository repository) {
        this.repository = repository;
    }

    /**
     * Returns all organizations.
     */
    public List<OrganizationResponse> listOrganizations() {
        return repository.listOrganizations();
    }
}