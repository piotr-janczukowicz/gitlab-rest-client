package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupCreateFoundationalAgentsStatuse(String reference, boolean enabled) {
    public GitLabGroupCreateFoundationalAgentsStatuse {
        requireNonNull(reference, "reference");
    }
}
