package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSitesGetStatusFilterBuilder {

    private Boolean refresh;

    private GitLabGeoSitesGetStatusFilterBuilder() {}

    public static GitLabGeoSitesGetStatusFilterBuilder builder() {
        return new GitLabGeoSitesGetStatusFilterBuilder();
    }

    public static GitLabGeoSitesGetStatusFilterBuilder builder(final GitLabGeoSitesGetStatusFilter from) {
        return new GitLabGeoSitesGetStatusFilterBuilder()
                .refresh(from.refresh());
    }

    public GitLabGeoSitesGetStatusFilterBuilder refresh(final Boolean refresh) {
        this.refresh = refresh;
        return this;
    }

    public GitLabGeoSitesGetStatusFilter build() {
        return new GitLabGeoSitesGetStatusFilter(refresh);
    }
}
