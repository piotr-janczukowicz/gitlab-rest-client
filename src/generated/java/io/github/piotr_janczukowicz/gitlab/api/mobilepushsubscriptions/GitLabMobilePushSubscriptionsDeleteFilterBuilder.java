package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMobilePushSubscriptionsDeleteFilterBuilder {

    private String deviceToken;

    private GitLabMobilePushSubscriptionsDeleteFilterBuilder() {}

    public static GitLabMobilePushSubscriptionsDeleteFilterBuilder builder() {
        return new GitLabMobilePushSubscriptionsDeleteFilterBuilder();
    }

    public static GitLabMobilePushSubscriptionsDeleteFilterBuilder builder(final GitLabMobilePushSubscriptionsDeleteFilter from) {
        return new GitLabMobilePushSubscriptionsDeleteFilterBuilder()
                .deviceToken(from.deviceToken());
    }

    public GitLabMobilePushSubscriptionsDeleteFilterBuilder deviceToken(final String deviceToken) {
        this.deviceToken = deviceToken;
        return this;
    }

    public GitLabMobilePushSubscriptionsDeleteFilter build() {
        return new GitLabMobilePushSubscriptionsDeleteFilter(deviceToken);
    }
}
