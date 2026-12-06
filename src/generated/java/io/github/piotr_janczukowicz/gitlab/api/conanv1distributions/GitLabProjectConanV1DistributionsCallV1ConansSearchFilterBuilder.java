package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder {

    private String q;
    private Boolean ignorecase;

    private GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder() {}

    public static GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder builder() {
        return new GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder();
    }

    public static GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder builder(final GitLabProjectConanV1DistributionsCallV1ConansSearchFilter from) {
        return new GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder()
                .q(from.q())
                .ignorecase(from.ignorecase());
    }

    public GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabProjectConanV1DistributionsCallV1ConansSearchFilterBuilder ignorecase(final Boolean ignorecase) {
        this.ignorecase = ignorecase;
        return this;
    }

    public GitLabProjectConanV1DistributionsCallV1ConansSearchFilter build() {
        return new GitLabProjectConanV1DistributionsCallV1ConansSearchFilter(q, ignorecase);
    }
}
