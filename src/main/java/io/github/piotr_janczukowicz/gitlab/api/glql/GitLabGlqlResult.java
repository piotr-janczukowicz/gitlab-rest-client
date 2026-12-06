package io.github.piotr_janczukowicz.gitlab.api.glql;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlqlResult(
        @Nullable GitLabGlqlData data,
        @Nullable String error,
        @Nullable List<GitLabGlqlField> fields,
        @Nullable Boolean success) {}
