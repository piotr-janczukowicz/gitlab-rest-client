package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDebianPackagesAuthorizePayload(
        @Nullable String distribution, @Nullable String component) {
    public GitLabProjectDebianPackagesAuthorizePayload {
        requireMatches(distribution, GitLabSchemaPatterns.DEBIAN_NAME, "distribution");
        requireMatches(component, GitLabSchemaPatterns.DEBIAN_COMPONENT, "component");
        if (distribution != null && component == null) {
            throw new IllegalArgumentException("component is required when distribution is given");
        }
    }
}
