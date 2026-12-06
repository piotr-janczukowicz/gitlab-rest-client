package io.github.piotr_janczukowicz.gitlab.api.issuelinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIssueLinksCreatePayloadBuilder {

    private GitLabProjectIssueLinksCreateTargetProjectId targetProjectId;
    private GitLabProjectIssueLinksCreateTargetIssueIid targetIssueIid;
    private GitLabIssueLinkType linkType;

    private GitLabProjectIssueLinksCreatePayloadBuilder() {}

    public static GitLabProjectIssueLinksCreatePayloadBuilder builder() {
        return new GitLabProjectIssueLinksCreatePayloadBuilder();
    }

    public static GitLabProjectIssueLinksCreatePayloadBuilder builder(final GitLabProjectIssueLinksCreatePayload from) {
        return new GitLabProjectIssueLinksCreatePayloadBuilder()
                .targetProjectId(from.targetProjectId())
                .targetIssueIid(from.targetIssueIid())
                .linkType(from.linkType());
    }

    public GitLabProjectIssueLinksCreatePayloadBuilder targetProjectId(final GitLabProjectIssueLinksCreateTargetProjectId targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabProjectIssueLinksCreatePayloadBuilder targetIssueIid(final GitLabProjectIssueLinksCreateTargetIssueIid targetIssueIid) {
        this.targetIssueIid = targetIssueIid;
        return this;
    }

    public GitLabProjectIssueLinksCreatePayloadBuilder linkType(final GitLabIssueLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectIssueLinksCreatePayload build() {
        return new GitLabProjectIssueLinksCreatePayload(targetProjectId, targetIssueIid, linkType);
    }
}
