package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIssueBoardsUpdatePayloadBuilder {

    private String name;
    private Boolean hideBacklogList;
    private Boolean hideClosedList;
    private Long assigneeId;
    private Long milestoneId;
    private String labels;
    private Integer weight;

    private GitLabGroupIssueBoardsUpdatePayloadBuilder() {}

    public static GitLabGroupIssueBoardsUpdatePayloadBuilder builder() {
        return new GitLabGroupIssueBoardsUpdatePayloadBuilder();
    }

    public static GitLabGroupIssueBoardsUpdatePayloadBuilder builder(final GitLabGroupIssueBoardsUpdatePayload from) {
        return new GitLabGroupIssueBoardsUpdatePayloadBuilder()
                .name(from.name())
                .hideBacklogList(from.hideBacklogList())
                .hideClosedList(from.hideClosedList())
                .assigneeId(from.assigneeId())
                .milestoneId(from.milestoneId())
                .labels(from.labels())
                .weight(from.weight());
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder hideBacklogList(final Boolean hideBacklogList) {
        this.hideBacklogList = hideBacklogList;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder hideClosedList(final Boolean hideClosedList) {
        this.hideClosedList = hideClosedList;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder labels(final String labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayloadBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupIssueBoardsUpdatePayload build() {
        return new GitLabGroupIssueBoardsUpdatePayload(name, hideBacklogList, hideClosedList, assigneeId, milestoneId, labels, weight);
    }
}
