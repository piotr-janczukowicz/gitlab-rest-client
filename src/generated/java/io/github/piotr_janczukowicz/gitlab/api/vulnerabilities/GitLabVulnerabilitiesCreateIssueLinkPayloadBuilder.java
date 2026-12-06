package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder {

    private long targetIssueIid;
    private String targetProjectId;
    private String linkType;

    private GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder() {}

    public static GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder builder() {
        return new GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder();
    }

    public static GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder builder(final GitLabVulnerabilitiesCreateIssueLinkPayload from) {
        return new GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder()
                .targetIssueIid(from.targetIssueIid())
                .targetProjectId(from.targetProjectId())
                .linkType(from.linkType());
    }

    public GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder targetIssueIid(final long targetIssueIid) {
        this.targetIssueIid = targetIssueIid;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder targetProjectId(final String targetProjectId) {
        this.targetProjectId = targetProjectId;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueLinkPayloadBuilder linkType(final String linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueLinkPayload build() {
        return new GitLabVulnerabilitiesCreateIssueLinkPayload(targetIssueIid, targetProjectId, linkType);
    }
}
