package io.github.piotr_janczukowicz.gitlab.api.resourceweightevents;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabResourceWeightEventBuilder {

    private Long id;
    private GitLabUserBasic user;
    private Instant createdAt;
    private Long issueId;
    private Integer weight;

    private GitLabResourceWeightEventBuilder() {}

    public static GitLabResourceWeightEventBuilder builder() {
        return new GitLabResourceWeightEventBuilder();
    }

    public static GitLabResourceWeightEventBuilder builder(final GitLabResourceWeightEvent from) {
        return new GitLabResourceWeightEventBuilder()
                .id(from.id())
                .user(from.user())
                .createdAt(from.createdAt())
                .issueId(from.issueId())
                .weight(from.weight());
    }

    public GitLabResourceWeightEventBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabResourceWeightEventBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabResourceWeightEventBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabResourceWeightEventBuilder issueId(final Long issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitLabResourceWeightEventBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabResourceWeightEvent build() {
        return new GitLabResourceWeightEvent(id, user, createdAt, issueId, weight);
    }
}
