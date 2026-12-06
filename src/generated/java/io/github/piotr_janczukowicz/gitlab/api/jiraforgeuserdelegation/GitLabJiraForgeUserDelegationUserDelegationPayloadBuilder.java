package io.github.piotr_janczukowicz.gitlab.api.jiraforgeuserdelegation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder {

    private String accountId;
    private String cloudId;

    private GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder() {}

    public static GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder() {
        return new GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder();
    }

    public static GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder builder(final GitLabJiraForgeUserDelegationUserDelegationPayload from) {
        return new GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder()
                .accountId(from.accountId())
                .cloudId(from.cloudId());
    }

    public GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder accountId(final String accountId) {
        this.accountId = accountId;
        return this;
    }

    public GitLabJiraForgeUserDelegationUserDelegationPayloadBuilder cloudId(final String cloudId) {
        this.cloudId = cloudId;
        return this;
    }

    public GitLabJiraForgeUserDelegationUserDelegationPayload build() {
        return new GitLabJiraForgeUserDelegationUserDelegationPayload(accountId, cloudId);
    }
}
