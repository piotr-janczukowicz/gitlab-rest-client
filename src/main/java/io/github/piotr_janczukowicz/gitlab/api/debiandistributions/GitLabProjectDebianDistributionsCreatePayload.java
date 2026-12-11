package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDebianDistributionsCreatePayload(
        String codename,
        @Nullable String suite,
        @Nullable String origin,
        @Nullable String label,
        @Nullable String version,
        @Nullable String description,
        @Nullable Integer validTimeDurationSeconds,
        @Nullable List<String> components,
        @Nullable List<String> architectures) {
    public GitLabProjectDebianDistributionsCreatePayload {
        requireNonNull(codename, "codename");
        requireMatches(codename, GitLabSchemaPatterns.DEBIAN_NAME, "codename");
        requireMatches(suite, GitLabSchemaPatterns.DEBIAN_NAME, "suite");
        requireMatches(origin, GitLabSchemaPatterns.DEBIAN_NAME, "origin");
        requireMatches(label, GitLabSchemaPatterns.DEBIAN_NAME, "label");
        requireMatches(version, GitLabSchemaPatterns.DEBIAN_VERSION, "version");
        components = ListUtils.copy(components);
        architectures = ListUtils.copy(architectures);
    }
}
