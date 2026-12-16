package org.ddm.organizations.api.controllers;

import java.util.List;

import org.ddm.organizations.api.schemas.OrganizationResponse;
import org.ddm.organizations.api.services.OrganizationsService;
import org.ddm.shared.schemas.ApiResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles organization requests.
 */
@RestController
@RequestMapping("/api/organizations")
public class OrganizationsController {

    private final OrganizationsService service;

    public OrganizationsController(OrganizationsService service) {
        this.service = service;
    }

    /**
     * Lists all organizations.
     */
    @GetMapping
    public ApiResponse<List<OrganizationResponse>> listOrganizations() {
        var response = service.listOrganizations();

        return ApiResponse.success(
            "Organizations listed successfully",
            response
        );
    }
}