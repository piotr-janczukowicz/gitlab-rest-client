package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesGetChangelogFilter(
        String version,
        @Nullable String from,
        @Nullable String to,
        @Nullable Instant date,
        @Nullable String trailer,
        @Nullable String configFile,
        @Nullable String configFileRef) {
    private static final String PARAM_VERSION = "version";

    public GitLabProjectRepositoriesGetChangelogFilter {
        requireNotBlank(version, PARAM_VERSION);
        requireMatches(version, GitLabSchemaPatterns.SEMVER, PARAM_VERSION);
        requireMaxLength(trailer, 255, "trailer");
    }

    public static GitLabProjectRepositoriesGetChangelogFilter of(final String version) {
        return GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                .version(version)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text(PARAM_VERSION, version)
                .text("from", from)
                .text("to", to)
                .value("date", date)
                .text("trailer", trailer)
                .text("config_file", configFile)
                .text("config_file_ref", configFileRef)
                .build();
    }
}
