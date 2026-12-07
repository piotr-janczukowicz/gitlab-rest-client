package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder {

    private boolean subscribed;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder()
                .subscribed(from.subscribed());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder subscribed(final boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications(subscribed);
    }
}
