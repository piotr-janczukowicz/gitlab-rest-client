package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabLicense(
        @Nullable String key,
        @Nullable String name,
        @Nullable String nickname,
        @Nullable String htmlUrl,
        @Nullable String sourceUrl,
        @Nullable Boolean popular,
        @Nullable String description,
        @Nullable List<String> conditions,
        @Nullable List<String> permissions,
        @Nullable List<String> limitations,
        @Nullable String content)
        implements GitLabProjectTemplatesGetVariants {}
