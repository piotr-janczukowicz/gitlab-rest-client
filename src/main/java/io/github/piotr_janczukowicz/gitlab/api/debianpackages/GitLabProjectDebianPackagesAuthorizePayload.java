package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDebianPackagesAuthorizePayload(
        @Nullable String distribution, String component) {
    public GitLabProjectDebianPackagesAuthorizePayload {
        requireMatches(distribution, GitLabSchemaPatterns.DEBIAN_NAME, "distribution");
        requireNonNull(component, "component");
        requireMatches(component, GitLabSchemaPatterns.DEBIAN_COMPONENT, "component");
    }
}
