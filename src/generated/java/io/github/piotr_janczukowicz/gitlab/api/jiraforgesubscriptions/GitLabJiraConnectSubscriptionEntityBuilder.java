package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabJiraConnectSubscriptionEntityBuilder {

    private Instant createdAt;
    private String unlinkPath;
    private GitLabJiraConnectGroupEntity group;

    private GitLabJiraConnectSubscriptionEntityBuilder() {}

    public static GitLabJiraConnectSubscriptionEntityBuilder builder() {
        return new GitLabJiraConnectSubscriptionEntityBuilder();
    }

    public static GitLabJiraConnectSubscriptionEntityBuilder builder(final GitLabJiraConnectSubscriptionEntity from) {
        return new GitLabJiraConnectSubscriptionEntityBuilder()
                .createdAt(from.createdAt())
                .unlinkPath(from.unlinkPath())
                .group(from.group());
    }

    public GitLabJiraConnectSubscriptionEntityBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabJiraConnectSubscriptionEntityBuilder unlinkPath(final String unlinkPath) {
        this.unlinkPath = unlinkPath;
        return this;
    }

    public GitLabJiraConnectSubscriptionEntityBuilder group(final GitLabJiraConnectGroupEntity group) {
        this.group = group;
        return this;
    }

    public GitLabJiraConnectSubscriptionEntity build() {
        return new GitLabJiraConnectSubscriptionEntity(createdAt, unlinkPath, group);
    }
}
