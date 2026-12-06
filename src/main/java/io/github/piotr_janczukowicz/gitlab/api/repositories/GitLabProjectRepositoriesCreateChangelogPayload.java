package io.github.piotr_janczukowicz.gitlab.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesCreateChangelogPayload(
        @Nullable String from,
        @Nullable String to,
        @Nullable Instant date,
        @Nullable String trailer,
        @Nullable String configFile,
        @Nullable String configFileRef,
        @Nullable String branch,
        @Nullable String file,
        @Nullable String message) {}
