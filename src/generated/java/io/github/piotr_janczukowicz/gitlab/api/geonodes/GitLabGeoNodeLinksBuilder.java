package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeLinksBuilder {

    private String self;
    private String status;
    private String repair;

    private GitLabGeoNodeLinksBuilder() {}

    public static GitLabGeoNodeLinksBuilder builder() {
        return new GitLabGeoNodeLinksBuilder();
    }

    public static GitLabGeoNodeLinksBuilder builder(final GitLabGeoNodeLinks from) {
        return new GitLabGeoNodeLinksBuilder()
                .self(from.self())
                .status(from.status())
                .repair(from.repair());
    }

    public GitLabGeoNodeLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabGeoNodeLinksBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabGeoNodeLinksBuilder repair(final String repair) {
        this.repair = repair;
        return this;
    }

    public GitLabGeoNodeLinks build() {
        return new GitLabGeoNodeLinks(self, status, repair);
    }
}
