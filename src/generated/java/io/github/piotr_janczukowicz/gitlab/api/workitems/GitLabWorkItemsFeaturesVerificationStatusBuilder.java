package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesVerificationStatusBuilder {

    private GitLabWorkItemsFeaturesVerificationStatusVerificationStatus verificationStatus;

    private GitLabWorkItemsFeaturesVerificationStatusBuilder() {}

    public static GitLabWorkItemsFeaturesVerificationStatusBuilder builder() {
        return new GitLabWorkItemsFeaturesVerificationStatusBuilder();
    }

    public static GitLabWorkItemsFeaturesVerificationStatusBuilder builder(final GitLabWorkItemsFeaturesVerificationStatus from) {
        return new GitLabWorkItemsFeaturesVerificationStatusBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabWorkItemsFeaturesVerificationStatusBuilder verificationStatus(final GitLabWorkItemsFeaturesVerificationStatusVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesVerificationStatus build() {
        return new GitLabWorkItemsFeaturesVerificationStatus(verificationStatus);
    }
}
