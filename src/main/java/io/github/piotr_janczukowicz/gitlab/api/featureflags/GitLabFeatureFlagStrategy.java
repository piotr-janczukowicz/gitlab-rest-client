package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeatureFlagStrategy(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Map<String, String> parameters,
        @Nullable List<GitLabFeatureFlagScope> scopes,
        @Nullable GitLabFeatureFlagBasicUserList userList) {}
