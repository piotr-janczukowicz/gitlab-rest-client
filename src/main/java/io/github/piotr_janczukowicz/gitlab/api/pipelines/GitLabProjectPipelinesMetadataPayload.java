package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesMetadataPayload(String name) {
    public GitLabProjectPipelinesMetadataPayload {
        requireNonNull(name, "name");
    }
}
