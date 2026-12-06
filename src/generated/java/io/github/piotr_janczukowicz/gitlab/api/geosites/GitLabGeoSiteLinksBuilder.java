package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteLinksBuilder {

    private String self;
    private String status;
    private String repair;

    private GitLabGeoSiteLinksBuilder() {}

    public static GitLabGeoSiteLinksBuilder builder() {
        return new GitLabGeoSiteLinksBuilder();
    }

    public static GitLabGeoSiteLinksBuilder builder(final GitLabGeoSiteLinks from) {
        return new GitLabGeoSiteLinksBuilder()
                .self(from.self())
                .status(from.status())
                .repair(from.repair());
    }

    public GitLabGeoSiteLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabGeoSiteLinksBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabGeoSiteLinksBuilder repair(final String repair) {
        this.repair = repair;
        return this;
    }

    public GitLabGeoSiteLinks build() {
        return new GitLabGeoSiteLinks(self, status, repair);
    }
}
