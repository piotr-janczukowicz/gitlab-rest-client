package io.github.piotr_janczukowicz.gitlab.api.glql;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlqlField(
        @Nullable String key,
        @Nullable String label,
        @Nullable String name,
        @Nullable String field,
        @Nullable String type,

        @Nullable Map<String, Object> parameters) {}
