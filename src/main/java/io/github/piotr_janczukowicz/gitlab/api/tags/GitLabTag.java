package io.github.piotr_janczukowicz.gitlab.api.tags;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTag(
        @Nullable String name,
        @Nullable String message,
        @Nullable String target,
        @Nullable GitLabCommit commit,
        @Nullable GitLabTagRelease release,
        @JsonProperty("protected") @Nullable Boolean isProtected,
        @Nullable Instant createdAt) {}
