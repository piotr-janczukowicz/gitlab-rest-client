package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabServiceDataCreateIncrementUniqueUserPayload(String event) {
    public GitLabServiceDataCreateIncrementUniqueUserPayload {
        requireNonNull(event, "event");
    }
}
