package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder {

    private int limit;
    private Integer ttl;

    private GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder() {}

    public static GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder() {
        return new GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder();
    }

    public static GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder(final GitLabSidekiqUpdateConcurrencyLimitPayload from) {
        return new GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder()
                .limit(from.limit())
                .ttl(from.ttl());
    }

    public GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder limit(final int limit) {
        this.limit = limit;
        return this;
    }

    public GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder ttl(final Integer ttl) {
        this.ttl = ttl;
        return this;
    }

    public GitLabSidekiqUpdateConcurrencyLimitPayload build() {
        return new GitLabSidekiqUpdateConcurrencyLimitPayload(limit, ttl);
    }
}
