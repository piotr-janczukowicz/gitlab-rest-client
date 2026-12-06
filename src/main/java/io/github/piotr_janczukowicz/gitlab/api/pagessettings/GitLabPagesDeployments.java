package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPagesDeployments(
        @Nullable Instant createdAt,
        @Nullable String url,
        @Nullable String pathPrefix,
        @Nullable String rootDirectory) {}
