package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCdRolloutBuilder {

    private Long id;
    private Long iid;
    private String state;
    private String workflowRef;
    private Instant startedAt;
    private Instant finishedAt;

    private GitLabCdRolloutBuilder() {}

    public static GitLabCdRolloutBuilder builder() {
        return new GitLabCdRolloutBuilder();
    }

    public static GitLabCdRolloutBuilder builder(final GitLabCdRollout from) {
        return new GitLabCdRolloutBuilder()
                .id(from.id())
                .iid(from.iid())
                .state(from.state())
                .workflowRef(from.workflowRef())
                .startedAt(from.startedAt())
                .finishedAt(from.finishedAt());
    }

    public GitLabCdRolloutBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCdRolloutBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCdRolloutBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabCdRolloutBuilder workflowRef(final String workflowRef) {
        this.workflowRef = workflowRef;
        return this;
    }

    public GitLabCdRolloutBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitLabCdRolloutBuilder finishedAt(final Instant finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }

    public GitLabCdRollout build() {
        return new GitLabCdRollout(id, iid, state, workflowRef, startedAt, finishedAt);
    }
}
