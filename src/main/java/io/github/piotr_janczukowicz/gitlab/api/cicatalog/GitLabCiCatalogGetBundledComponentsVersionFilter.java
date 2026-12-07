package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiCatalogGetBundledComponentsVersionFilter(String serverFqdn, String fullPath, String semver) {
    public GitLabCiCatalogGetBundledComponentsVersionFilter {
        requireNotBlank(serverFqdn, "serverFqdn");
        requireNotBlank(fullPath, "fullPath");
        requireNotBlank(semver, "semver");
    }

    public static GitLabCiCatalogGetBundledComponentsVersionFilter of(
            final String serverFqdn, final String fullPath, final String semver) {
        return GitLabCiCatalogGetBundledComponentsVersionFilterBuilder.builder()
                .serverFqdn(serverFqdn)
                .fullPath(fullPath)
                .semver(semver)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("server_fqdn", serverFqdn)
                .text("full_path", fullPath)
                .text("semver", semver)
                .build();
    }
}
