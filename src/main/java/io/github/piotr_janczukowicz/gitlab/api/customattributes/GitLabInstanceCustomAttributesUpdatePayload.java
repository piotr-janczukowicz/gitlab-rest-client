package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceCustomAttributesUpdatePayload(String value) {
    public GitLabInstanceCustomAttributesUpdatePayload {
        requireNonNull(value, "value");
    }
}
