package org.ddm.organizations.api.repositories;

import java.util.List;

import org.ddm.organizations.api.schemas.OrganizationResponse;

import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Provides database access for the organizations module.
 */
public class OrganizationsRepository {

    private final JdbcTemplate db;

    public OrganizationsRepository(JdbcTemplate db) {
        this.db = db;
    }

    /**
     * Returns all organizations.
     */
    public List<OrganizationResponse> listOrganizations() {
        var query = """
            SELECT id, name, created_at
            FROM organizations
            ORDER BY id ASC
            """;

        return db.query(query, (rs, rowNum) ->
            new OrganizationResponse(
                rs.getLong("id"),
                rs.getString("name"),
                rs.getTimestamp("created_at").toInstant()
            )
        );
    }
}