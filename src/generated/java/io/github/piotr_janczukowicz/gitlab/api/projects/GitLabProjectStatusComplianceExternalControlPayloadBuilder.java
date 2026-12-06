package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectStatusComplianceExternalControlPayloadBuilder {

    private GitLabProjectStatusComplianceExternalControlStatus status;

    private GitLabProjectStatusComplianceExternalControlPayloadBuilder() {}

    public static GitLabProjectStatusComplianceExternalControlPayloadBuilder builder() {
        return new GitLabProjectStatusComplianceExternalControlPayloadBuilder();
    }

    public static GitLabProjectStatusComplianceExternalControlPayloadBuilder builder(final GitLabProjectStatusComplianceExternalControlPayload from) {
        return new GitLabProjectStatusComplianceExternalControlPayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectStatusComplianceExternalControlPayloadBuilder status(final GitLabProjectStatusComplianceExternalControlStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectStatusComplianceExternalControlPayload build() {
        return new GitLabProjectStatusComplianceExternalControlPayload(status);
    }
}
