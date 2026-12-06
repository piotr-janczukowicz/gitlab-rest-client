package io.github.piotr_janczukowicz.gitlab.api.topics;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTopicsMergePayload(long sourceTopicId, long targetTopicId) {}
