package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabLicenseBasic(
        @Nullable String key,
        @Nullable String name,
        @Nullable String nickname,
        @Nullable String htmlUrl,
        @Nullable String sourceUrl) {}
