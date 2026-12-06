package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder {

    private String q;
    private Boolean ignorecase;

    private GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder() {}

    public static GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder builder() {
        return new GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder();
    }

    public static GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder builder(final GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter from) {
        return new GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder()
                .q(from.q())
                .ignorecase(from.ignorecase());
    }

    public GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilterBuilder ignorecase(final Boolean ignorecase) {
        this.ignorecase = ignorecase;
        return this;
    }

    public GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter build() {
        return new GitLabProjectConanV1DistributionsCallProjectV1ConansSearchFilter(q, ignorecase);
    }
}
