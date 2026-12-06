package io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMetricImage(
        @Nullable Long id,
        @Nullable Instant createdAt,
        @Nullable String filename,
        @Nullable String filePath,
        @Nullable String url,
        @Nullable String urlText) {}
