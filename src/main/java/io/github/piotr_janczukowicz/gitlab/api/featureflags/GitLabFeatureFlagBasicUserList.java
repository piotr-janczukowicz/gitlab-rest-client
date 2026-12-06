package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabFeatureFlagBasicUserList(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String name,
        @Nullable String userXids) {}
