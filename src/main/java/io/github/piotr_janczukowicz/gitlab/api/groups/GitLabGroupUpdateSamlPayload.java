package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateSamlPayload(String externUid) {
    public GitLabGroupUpdateSamlPayload {
        requireNonNull(externUid, "externUid");
    }
}
