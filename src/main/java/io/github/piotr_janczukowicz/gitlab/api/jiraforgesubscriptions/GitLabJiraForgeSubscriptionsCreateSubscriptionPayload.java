package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraForgeSubscriptionsCreateSubscriptionPayload(String namespacePath) {
    public GitLabJiraForgeSubscriptionsCreateSubscriptionPayload {
        requireNonNull(namespacePath, "namespacePath");
        requireMaxLength(namespacePath, 255, "namespacePath");
    }
}
