package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder {

    private String q;
    private Boolean ignorecase;

    private GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder() {}

    public static GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder builder() {
        return new GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder();
    }

    public static GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder builder(final GitLabProjectConanV2DistributionsCallV2ConansSearchFilter from) {
        return new GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder()
                .q(from.q())
                .ignorecase(from.ignorecase());
    }

    public GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder q(final String q) {
        this.q = q;
        return this;
    }

    public GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder ignorecase(final Boolean ignorecase) {
        this.ignorecase = ignorecase;
        return this;
    }

    public GitLabProjectConanV2DistributionsCallV2ConansSearchFilter build() {
        return new GitLabProjectConanV2DistributionsCallV2ConansSearchFilter(q, ignorecase);
    }
}
