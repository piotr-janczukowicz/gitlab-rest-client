package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOpenSourceLicenseTemplatesListFilterBuilder {

    private Boolean popular;

    private GitLabOpenSourceLicenseTemplatesListFilterBuilder() {}

    public static GitLabOpenSourceLicenseTemplatesListFilterBuilder builder() {
        return new GitLabOpenSourceLicenseTemplatesListFilterBuilder();
    }

    public static GitLabOpenSourceLicenseTemplatesListFilterBuilder builder(final GitLabOpenSourceLicenseTemplatesListFilter from) {
        return new GitLabOpenSourceLicenseTemplatesListFilterBuilder()
                .popular(from.popular());
    }

    public GitLabOpenSourceLicenseTemplatesListFilterBuilder popular(final Boolean popular) {
        this.popular = popular;
        return this;
    }

    public GitLabOpenSourceLicenseTemplatesListFilter build() {
        return new GitLabOpenSourceLicenseTemplatesListFilter(popular);
    }
}
