package io.github.piotr_janczukowicz.gitlab.api.labels;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabProjectLabelsPromotePayload(String name) {
    public GitLabProjectLabelsPromotePayload {
        requireNonNull(name, "name");
    }
}
