package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext(
        @JsonProperty("Category") String category,
        @JsonProperty("Content") String content) {
    public GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContext {
        requireNonNull(category, "category");
        requireNonNull(content, "content");
    }
}
