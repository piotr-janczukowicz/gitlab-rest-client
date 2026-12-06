package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTestCaseEntity(
        @Nullable String status,
        @Nullable String name,
        @Nullable String classname,
        @Nullable String file,
        @Nullable Double executionTime,
        @Nullable String systemOutput,
        @Nullable String stackTrace,

        @Nullable Map<String, Object> recentFailures,
        @Nullable String attachmentUrl) {}
