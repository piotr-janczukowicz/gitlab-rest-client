package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder {

    private boolean subscribed;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder()
                .subscribed(from.subscribed());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder subscribed(final boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications(subscribed);
    }
}
