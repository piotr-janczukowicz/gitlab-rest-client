package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder {

    private GitLabVerificationStatusVerificationStatus verificationStatus;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder()
                .verificationStatus(from.verificationStatus());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder verificationStatus(final GitLabVerificationStatusVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus(verificationStatus);
    }
}
