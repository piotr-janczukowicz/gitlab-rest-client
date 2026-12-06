package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectFeatureFlagUserListsCreatePayload(String name, String userXids) {
    public GitLabProjectFeatureFlagUserListsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(userXids, "userXids");
    }
}
