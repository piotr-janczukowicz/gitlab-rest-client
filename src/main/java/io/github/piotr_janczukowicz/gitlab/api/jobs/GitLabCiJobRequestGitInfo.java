package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiJobRequestGitInfo(
        @Nullable String repoUrl,
        @Nullable String ref,
        @Nullable String sha,
        @Nullable String beforeSha,
        @Nullable String refType,
        @Nullable List<String> refspecs,
        @Nullable String depth,
        @Nullable String repoObjectFormat,
        @JsonProperty("protected") @Nullable Boolean isProtected) {}
