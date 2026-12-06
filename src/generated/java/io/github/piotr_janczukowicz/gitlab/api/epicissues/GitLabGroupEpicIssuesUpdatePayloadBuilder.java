package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEpicIssuesUpdatePayloadBuilder {

    private GitLabGroupEpicIssuesUpdateMoveBeforeId moveBeforeId;
    private GitLabGroupEpicIssuesUpdateMoveAfterId moveAfterId;
    private Integer page;
    private Integer perPage;

    private GitLabGroupEpicIssuesUpdatePayloadBuilder() {}

    public static GitLabGroupEpicIssuesUpdatePayloadBuilder builder() {
        return new GitLabGroupEpicIssuesUpdatePayloadBuilder();
    }

    public static GitLabGroupEpicIssuesUpdatePayloadBuilder builder(final GitLabGroupEpicIssuesUpdatePayload from) {
        return new GitLabGroupEpicIssuesUpdatePayloadBuilder()
                .moveBeforeId(from.moveBeforeId())
                .moveAfterId(from.moveAfterId())
                .page(from.page())
                .perPage(from.perPage());
    }

    public GitLabGroupEpicIssuesUpdatePayloadBuilder moveBeforeId(final GitLabGroupEpicIssuesUpdateMoveBeforeId moveBeforeId) {
        this.moveBeforeId = moveBeforeId;
        return this;
    }

    public GitLabGroupEpicIssuesUpdatePayloadBuilder moveAfterId(final GitLabGroupEpicIssuesUpdateMoveAfterId moveAfterId) {
        this.moveAfterId = moveAfterId;
        return this;
    }

    public GitLabGroupEpicIssuesUpdatePayloadBuilder page(final Integer page) {
        this.page = page;
        return this;
    }

    public GitLabGroupEpicIssuesUpdatePayloadBuilder perPage(final Integer perPage) {
        this.perPage = perPage;
        return this;
    }

    public GitLabGroupEpicIssuesUpdatePayload build() {
        return new GitLabGroupEpicIssuesUpdatePayload(moveBeforeId, moveAfterId, page, perPage);
    }
}
