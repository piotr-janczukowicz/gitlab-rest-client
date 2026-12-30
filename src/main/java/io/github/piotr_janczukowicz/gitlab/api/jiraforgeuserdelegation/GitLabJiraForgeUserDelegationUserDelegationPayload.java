package io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraForgeUserDelegationUserDelegationPayload(
        String accountId, String cloudId, @Nullable String appId) {
    public GitLabJiraForgeUserDelegationUserDelegationPayload {
        requireNonNull(accountId, "accountId");
        requireMaxLength(accountId, 255, "accountId");
        requireNonNull(cloudId, "cloudId");
        requireMaxLength(cloudId, 255, "cloudId");
        requireMaxLength(appId, 255, "appId");
    }
}
