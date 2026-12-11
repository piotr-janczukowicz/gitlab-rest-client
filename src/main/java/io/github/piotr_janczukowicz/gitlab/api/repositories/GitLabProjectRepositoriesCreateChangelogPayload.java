package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesCreateChangelogPayload(
        String version,
        @Nullable String from,
        @Nullable String to,
        @Nullable Instant date,
        @Nullable String trailer,
        @Nullable String configFile,
        @Nullable String configFileRef,
        @Nullable String branch,
        @Nullable String file,
        @Nullable String message) {
    private static final String PARAM_VERSION = "version";

    public GitLabProjectRepositoriesCreateChangelogPayload {
        requireNonNull(version, PARAM_VERSION);
        requireMatches(requireMinLength(version, 1, PARAM_VERSION), GitLabSchemaPatterns.SEMVER, PARAM_VERSION);
        requireMaxLength(trailer, 255, "trailer");
    }
}
