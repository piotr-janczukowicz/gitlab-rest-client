package io.github.piotr_janczukowicz.gitlab.api.jiraconnectsubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder {

    private String jwt;
    private String namespacePath;

    private GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder() {}

    public static GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder builder() {
        return new GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder();
    }

    public static GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder builder(final GitLabJiraConnectSubscriptionsCreateSubscriptionPayload from) {
        return new GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder()
                .jwt(from.jwt())
                .namespacePath(from.namespacePath());
    }

    public GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder jwt(final String jwt) {
        this.jwt = jwt;
        return this;
    }

    public GitLabJiraConnectSubscriptionsCreateSubscriptionPayloadBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabJiraConnectSubscriptionsCreateSubscriptionPayload build() {
        return new GitLabJiraConnectSubscriptionsCreateSubscriptionPayload(jwt, namespacePath);
    }
}
