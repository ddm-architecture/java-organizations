package org.ddm.organizations.api.schemas;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

/**
 * Represents an organization.
 *
 * @param id organization ID
 * @param name organization name
 * @param createdAt creation timestamp
 */
public record OrganizationResponse(
    long id,
    String name,
    @JsonProperty("created_at") Instant createdAt
) {}