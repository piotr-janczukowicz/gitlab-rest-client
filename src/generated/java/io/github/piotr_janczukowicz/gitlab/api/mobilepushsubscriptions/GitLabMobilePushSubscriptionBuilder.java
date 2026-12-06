package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMobilePushSubscriptionBuilder {

    private Long id;
    private Instant createdAt;
    private GitLabMobilePushSubscriptionContentKey contentKey;

    private GitLabMobilePushSubscriptionBuilder() {}

    public static GitLabMobilePushSubscriptionBuilder builder() {
        return new GitLabMobilePushSubscriptionBuilder();
    }

    public static GitLabMobilePushSubscriptionBuilder builder(final GitLabMobilePushSubscription from) {
        return new GitLabMobilePushSubscriptionBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .contentKey(from.contentKey());
    }

    public GitLabMobilePushSubscriptionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMobilePushSubscriptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMobilePushSubscriptionBuilder contentKey(final GitLabMobilePushSubscriptionContentKey contentKey) {
        this.contentKey = contentKey;
        return this;
    }

    public GitLabMobilePushSubscription build() {
        return new GitLabMobilePushSubscription(id, createdAt, contentKey);
    }
}
