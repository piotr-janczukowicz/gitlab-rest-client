package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder {

    private Long id;
    private Instant spentAt;
    private Integer timeSpent;
    private GitLabUserBasic user;
    private String summary;

    private GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder() {}

    public static GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder builder() {
        return new GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder();
    }

    public static GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder builder(final GitLabWorkItemsFeaturesTimeTrackingTimelog from) {
        return new GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder()
                .id(from.id())
                .spentAt(from.spentAt())
                .timeSpent(from.timeSpent())
                .user(from.user())
                .summary(from.summary());
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder timeSpent(final Integer timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabWorkItemsFeaturesTimeTrackingTimelog build() {
        return new GitLabWorkItemsFeaturesTimeTrackingTimelog(id, spentAt, timeSpent, user, summary);
    }
}
