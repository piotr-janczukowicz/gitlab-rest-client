package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDetailedStatusEntity(
        @Nullable String icon,
        @Nullable String text,
        @Nullable String label,
        @Nullable String group,
        @Nullable String tooltip,
        @Nullable Boolean hasDetails,
        @Nullable String detailsPath,

        @Nullable Map<String, Object> illustration,
        @Nullable String favicon,
        @Nullable GitLabDetailedStatusEntityAction action) {}
