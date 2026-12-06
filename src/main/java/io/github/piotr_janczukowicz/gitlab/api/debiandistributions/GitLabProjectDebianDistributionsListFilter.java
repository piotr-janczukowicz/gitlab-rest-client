package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDebianDistributionsListFilter(
        @Nullable String codename,
        @Nullable String suite,
        @Nullable String origin,
        @Nullable String label,
        @Nullable String version,
        @Nullable String description,
        @Nullable Integer validTimeDurationSeconds,
        @Nullable List<String> components,
        @Nullable List<String> architectures) {
    public GitLabProjectDebianDistributionsListFilter {
        requireMatches(codename, GitLabSchemaPatterns.DEBIAN_NAME, "codename");
        requireMatches(suite, GitLabSchemaPatterns.DEBIAN_NAME, "suite");
        requireMatches(origin, GitLabSchemaPatterns.DEBIAN_NAME, "origin");
        requireMatches(label, GitLabSchemaPatterns.DEBIAN_NAME, "label");
        requireMatches(version, GitLabSchemaPatterns.DEBIAN_VERSION, "version");
        components = ListUtils.copy(components);
        architectures = ListUtils.copy(architectures);
    }

    public static GitLabProjectDebianDistributionsListFilter empty() {
        return GitLabProjectDebianDistributionsListFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("codename", codename)
                .text("suite", suite)
                .text("origin", origin)
                .text("label", label)
                .text("version", version)
                .text("description", description)
                .value("valid_time_duration_seconds", validTimeDurationSeconds)
                .list("components", components)
                .list("architectures", architectures)
                .build();
    }
}
