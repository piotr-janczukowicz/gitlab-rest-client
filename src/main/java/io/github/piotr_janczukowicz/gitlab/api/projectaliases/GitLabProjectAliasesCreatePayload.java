package io.github.piotr_janczukowicz.gitlab.api.projectaliases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAliasesCreatePayload(String projectId, String name) {
    public GitLabProjectAliasesCreatePayload {
        requireNonNull(projectId, "projectId");
        requireNonNull(name, "name");
    }
}
