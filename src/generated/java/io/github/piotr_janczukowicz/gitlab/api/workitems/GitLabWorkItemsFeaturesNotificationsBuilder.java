package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesNotificationsBuilder {

    private Boolean subscribed;

    private GitLabWorkItemsFeaturesNotificationsBuilder() {}

    public static GitLabWorkItemsFeaturesNotificationsBuilder builder() {
        return new GitLabWorkItemsFeaturesNotificationsBuilder();
    }

    public static GitLabWorkItemsFeaturesNotificationsBuilder builder(final GitLabWorkItemsFeaturesNotifications from) {
        return new GitLabWorkItemsFeaturesNotificationsBuilder()
                .subscribed(from.subscribed());
    }

    public GitLabWorkItemsFeaturesNotificationsBuilder subscribed(final Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabWorkItemsFeaturesNotifications build() {
        return new GitLabWorkItemsFeaturesNotifications(subscribed);
    }
}
