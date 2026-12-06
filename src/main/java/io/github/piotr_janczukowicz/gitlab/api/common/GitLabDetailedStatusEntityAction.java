package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDetailedStatusEntityAction(
        @Nullable String icon,
        @Nullable String title,
        @Nullable String path,
        @Nullable String method,
        @Nullable String buttonTitle,
        @Nullable String confirmationMessage) {}
