package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder {

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus verificationStatus;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder verificationStatus(final GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus(verificationStatus);
    }
}
