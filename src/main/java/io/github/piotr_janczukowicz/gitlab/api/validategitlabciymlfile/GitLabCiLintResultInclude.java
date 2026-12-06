package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiLintResultInclude(
        @Nullable String type,
        @Nullable String location,
        @Nullable String blob,
        @Nullable String raw,

        @Nullable Map<String, Object> extra,
        @Nullable String contextProject,
        @Nullable String contextSha) {}
