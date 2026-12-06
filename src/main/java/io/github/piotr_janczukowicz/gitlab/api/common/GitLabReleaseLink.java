package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabReleaseLink(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String url,
        @Nullable String directAssetUrl,
        @Nullable GitLabReleaseLinkType linkType) {}
