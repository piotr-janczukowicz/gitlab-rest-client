package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabJiraForgeSubscriptionsBuilder {

    private List<GitLabJiraConnectSubscriptionEntity> subscriptions;

    private GitLabJiraForgeSubscriptionsBuilder() {}

    public static GitLabJiraForgeSubscriptionsBuilder builder() {
        return new GitLabJiraForgeSubscriptionsBuilder();
    }

    public static GitLabJiraForgeSubscriptionsBuilder builder(final GitLabJiraForgeSubscriptions from) {
        return new GitLabJiraForgeSubscriptionsBuilder()
                .subscriptions(from.subscriptions());
    }

    public GitLabJiraForgeSubscriptionsBuilder subscriptions(final List<GitLabJiraConnectSubscriptionEntity> subscriptions) {
        this.subscriptions = subscriptions;
        return this;
    }

    public GitLabJiraForgeSubscriptions build() {
        return new GitLabJiraForgeSubscriptions(subscriptions);
    }
}
