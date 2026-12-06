package io.github.piotr_janczukowicz.gitlab.api.geosites;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoSiteStatusLinksBuilder {

    private String self;
    private String site;

    private GitLabGeoSiteStatusLinksBuilder() {}

    public static GitLabGeoSiteStatusLinksBuilder builder() {
        return new GitLabGeoSiteStatusLinksBuilder();
    }

    public static GitLabGeoSiteStatusLinksBuilder builder(final GitLabGeoSiteStatusLinks from) {
        return new GitLabGeoSiteStatusLinksBuilder()
                .self(from.self())
                .site(from.site());
    }

    public GitLabGeoSiteStatusLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabGeoSiteStatusLinksBuilder site(final String site) {
        this.site = site;
        return this;
    }

    public GitLabGeoSiteStatusLinks build() {
        return new GitLabGeoSiteStatusLinks(self, site);
    }
}
