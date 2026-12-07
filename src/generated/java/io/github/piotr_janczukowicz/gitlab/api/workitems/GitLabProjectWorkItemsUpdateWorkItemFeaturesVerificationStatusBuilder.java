package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder {

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus verificationStatus;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder verificationStatus(final GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus(verificationStatus);
    }
}
