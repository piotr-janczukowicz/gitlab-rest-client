package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiLintResult(
        @Nullable Boolean valid,
        @Nullable List<String> errors,
        @Nullable List<String> warnings,
        @Nullable String mergedYaml,
        @Nullable List<GitLabCiLintResultInclude> includes,

        @Nullable List<Map<String, Object>> jobs) {}
