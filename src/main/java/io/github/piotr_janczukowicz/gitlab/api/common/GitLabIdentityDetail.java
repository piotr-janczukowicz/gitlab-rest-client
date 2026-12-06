package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIdentityDetail(
        @Nullable String externUid,
        @Nullable Long userId,
        @Nullable Boolean active) {}
