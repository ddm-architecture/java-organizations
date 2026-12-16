# DDM — Organizations

Organizations module for the Distributed Development Monolith (DDM) architecture.

This module is responsible for organization-related business logic and data access. It can be developed, tested, and versioned independently while being integrated into the main application.

## Features

- Organization listing.
- Protected endpoints through externally configured authentication filters.
- Independent module development and testing.
- Integration with shared infrastructure and utilities.
- Explicit module configuration using Spring.

## Installation

This module is available on Maven Central.

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>io.github.ddm-architecture</groupId>
    <artifactId>java-organizations</artifactId>
    <version>0.1.0</version>
</dependency>
```

To install the module locally:

```bash
mvn clean install
```

## Standalone Execution

The module provides a standalone application for independent development and testing.

```bash
mvn clean spring-boot:test-run
```

List organizations using the mock authentication token:

```bash
curl http://localhost:8080/api/organizations \
  -H "Authorization: Bearer demo-token-1"
```

The standalone application includes its own database configuration, schema, seed data, and mock authentication filter.

These components are located under `src/test` and are not included in the published module artifact.

## Versioning

This module follows [Semantic Versioning](https://semver.org/).

To update the module version:

```bash
mvn versions:set -DnewVersion=0.2.0 -DgenerateBackupPoms=false
```

To publish a new version to Maven Central:

```bash
mvn clean deploy -Prelease
```

## Authentication Filters

This module demonstrates how authentication can be configured externally without introducing direct dependencies between business modules.

During standalone development and testing, the module uses a mock authentication filter registered through Spring's `FilterRegistrationBean`.

When integrated into the main application, the application registers its own authentication filter and determines which endpoints require authentication without requiring any changes to the module.

This approach allows multiple modules to share the same authentication mechanism while remaining independent of its implementation.

The mock authentication mechanism is intended exclusively for demonstration and testing purposes.

## Module Integration

The module exposes an explicit Spring configuration class that defines its components and dependencies.

To integrate the module into the main application, import `OrganizationsConfiguration`:

```java
import org.ddm.organizations.config.OrganizationsConfiguration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration(proxyBeanMethods = false)
@Import(OrganizationsConfiguration.class)
public class ModulesConfiguration {
}
```

The main application is responsible for providing the required infrastructure, configuring authentication filters, and managing database initialization.

## Architecture

This repository is part of the Distributed Development Monolith (DDM) architecture.

Organizations encapsulates organization-related business logic and data access within an independent module, using shared infrastructure provided by the `java-shared` package.

Authentication is configured externally, allowing the module to remain independent of the authentication implementation.

Although developed and versioned independently, this module is integrated into the main application and executed as part of a single deployable monolith.

## Related Repositories

- [DDM — Java Shared](https://github.com/ddm-architecture/java-shared)
- [DDM — Java Auth](https://github.com/ddm-architecture/java-auth)
- [DDM — Java Backend](https://github.com/ddm-architecture/java-backend)

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.