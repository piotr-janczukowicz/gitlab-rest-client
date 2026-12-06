package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabReleaseAssets(
        @Nullable Integer count,
        @Nullable List<GitLabReleaseSource> sources,
        @Nullable List<GitLabReleaseLink> links) {}
