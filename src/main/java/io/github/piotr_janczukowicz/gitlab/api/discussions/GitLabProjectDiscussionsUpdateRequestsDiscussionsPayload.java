package io.github.piotr_janczukowicz.gitlab.api.discussions;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload(boolean resolved) {}
