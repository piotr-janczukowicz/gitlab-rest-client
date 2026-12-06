package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder {

    private String namespacePath;

    private GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder() {}

    public static GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder builder() {
        return new GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder();
    }

    public static GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder builder(final GitLabJiraForgeSubscriptionsCreateSubscriptionPayload from) {
        return new GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder()
                .namespacePath(from.namespacePath());
    }

    public GitLabJiraForgeSubscriptionsCreateSubscriptionPayloadBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabJiraForgeSubscriptionsCreateSubscriptionPayload build() {
        return new GitLabJiraForgeSubscriptionsCreateSubscriptionPayload(namespacePath);
    }
}
