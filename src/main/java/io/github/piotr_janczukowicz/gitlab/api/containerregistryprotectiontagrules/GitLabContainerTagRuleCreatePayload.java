package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabContainerTagRuleCreatePayload(
        String tagNamePattern,
        GitLabContainerTagRuleCreateMinimumAccessLevelForPush minimumAccessLevelForPush,
        GitLabContainerTagRuleCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
    public GitLabContainerTagRuleCreatePayload {
        requireNonNull(tagNamePattern, "tagNamePattern");
        requireNonNull(minimumAccessLevelForPush, "minimumAccessLevelForPush");
        requireNonNull(minimumAccessLevelForDelete, "minimumAccessLevelForDelete");
    }
}
