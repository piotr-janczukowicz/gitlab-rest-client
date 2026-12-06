package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIssueBoardsCreateListPayloadBuilder {

    private Long labelId;
    private Long milestoneId;
    private Long iterationId;
    private Long assigneeId;
    private Long statusId;

    private GitLabGroupIssueBoardsCreateListPayloadBuilder() {}

    public static GitLabGroupIssueBoardsCreateListPayloadBuilder builder() {
        return new GitLabGroupIssueBoardsCreateListPayloadBuilder();
    }

    public static GitLabGroupIssueBoardsCreateListPayloadBuilder builder(final GitLabGroupIssueBoardsCreateListPayload from) {
        return new GitLabGroupIssueBoardsCreateListPayloadBuilder()
                .labelId(from.labelId())
                .milestoneId(from.milestoneId())
                .iterationId(from.iterationId())
                .assigneeId(from.assigneeId())
                .statusId(from.statusId());
    }

    public GitLabGroupIssueBoardsCreateListPayloadBuilder labelId(final Long labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabGroupIssueBoardsCreateListPayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupIssueBoardsCreateListPayloadBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupIssueBoardsCreateListPayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupIssueBoardsCreateListPayloadBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabGroupIssueBoardsCreateListPayload build() {
        return new GitLabGroupIssueBoardsCreateListPayload(labelId, milestoneId, iterationId, assigneeId, statusId);
    }
}
