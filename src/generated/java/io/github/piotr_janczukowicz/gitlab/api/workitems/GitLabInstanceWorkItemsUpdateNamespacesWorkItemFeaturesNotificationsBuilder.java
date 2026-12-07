package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder {

    private boolean subscribed;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder()
                .subscribed(from.subscribed());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder subscribed(final boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications(subscribed);
    }
}
