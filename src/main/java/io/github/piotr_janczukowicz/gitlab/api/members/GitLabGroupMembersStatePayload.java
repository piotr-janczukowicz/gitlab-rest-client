package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupMembersStatePayload(GitLabGroupMembersState state) {
    public GitLabGroupMembersStatePayload {
        requireNonNull(state, "state");
    }
}
