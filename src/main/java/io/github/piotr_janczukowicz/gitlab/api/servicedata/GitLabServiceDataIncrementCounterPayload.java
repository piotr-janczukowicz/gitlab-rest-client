package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabServiceDataIncrementCounterPayload(String event) {
    public GitLabServiceDataIncrementCounterPayload {
        requireNonNull(event, "event");
    }
}
