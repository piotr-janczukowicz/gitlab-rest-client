package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBurndownEventBuilder {

    private Instant createdAt;
    private Integer weight;
    private String action;

    private GitLabBurndownEventBuilder() {}

    public static GitLabBurndownEventBuilder builder() {
        return new GitLabBurndownEventBuilder();
    }

    public static GitLabBurndownEventBuilder builder(final GitLabBurndownEvent from) {
        return new GitLabBurndownEventBuilder()
                .createdAt(from.createdAt())
                .weight(from.weight())
                .action(from.action());
    }

    public GitLabBurndownEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBurndownEventBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabBurndownEventBuilder action(final String action) {
        this.action = action;
        return this;
    }

    public GitLabBurndownEvent build() {
        return new GitLabBurndownEvent(createdAt, weight, action);
    }
}
