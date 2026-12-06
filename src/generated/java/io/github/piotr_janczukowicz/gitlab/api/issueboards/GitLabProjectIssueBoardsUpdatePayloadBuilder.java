package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssueBoardsUpdatePayloadBuilder {

    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private Long assigneeId;
    private Long milestoneId;
    private String labels;
    private Integer weight;

    private GitLabProjectIssueBoardsUpdatePayloadBuilder() {}

    public static GitLabProjectIssueBoardsUpdatePayloadBuilder builder() {
        return new GitLabProjectIssueBoardsUpdatePayloadBuilder();
    }

    public static GitLabProjectIssueBoardsUpdatePayloadBuilder builder(final GitLabProjectIssueBoardsUpdatePayload from) {
        return new GitLabProjectIssueBoardsUpdatePayloadBuilder()
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .assigneeId(from.assigneeId())
                .milestoneId(from.milestoneId())
                .labels(from.labels())
                .weight(from.weight());
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayloadBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssueBoardsUpdatePayload build() {
        return new GitLabProjectIssueBoardsUpdatePayload(name, hideBacklogList, hideClosedList, assigneeId, milestoneId, labels, weight);
    }
}
