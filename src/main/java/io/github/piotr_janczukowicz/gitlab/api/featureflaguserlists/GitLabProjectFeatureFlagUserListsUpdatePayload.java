package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagUserListsUpdatePayload(
        @Nullable String name, @Nullable String userXids) {}
