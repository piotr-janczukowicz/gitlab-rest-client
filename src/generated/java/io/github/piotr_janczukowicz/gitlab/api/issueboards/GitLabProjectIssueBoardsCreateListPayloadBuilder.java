package io.github.piotr_janczukowicz.gitlab.api.issueboards;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssueBoardsCreateListPayloadBuilder {

    private Long labelId;
    private Long milestoneId;
    private Long iterationId;
    private Long assigneeId;
    private Long statusId;

    private GitLabProjectIssueBoardsCreateListPayloadBuilder() {}

    public static GitLabProjectIssueBoardsCreateListPayloadBuilder builder() {
        return new GitLabProjectIssueBoardsCreateListPayloadBuilder();
    }

    public static GitLabProjectIssueBoardsCreateListPayloadBuilder builder(final GitLabProjectIssueBoardsCreateListPayload from) {
        return new GitLabProjectIssueBoardsCreateListPayloadBuilder()
                .labelId(from.labelId())
                .milestoneId(from.milestoneId())
                .iterationId(from.iterationId())
                .assigneeId(from.assigneeId())
                .statusId(from.statusId());
    }

    public GitLabProjectIssueBoardsCreateListPayloadBuilder labelId(final Long labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabProjectIssueBoardsCreateListPayloadBuilder milestoneId(final Long milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssueBoardsCreateListPayloadBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectIssueBoardsCreateListPayloadBuilder assigneeId(final Long assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssueBoardsCreateListPayloadBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabProjectIssueBoardsCreateListPayload build() {
        return new GitLabProjectIssueBoardsCreateListPayload(labelId, milestoneId, iterationId, assigneeId, statusId);
    }
}
