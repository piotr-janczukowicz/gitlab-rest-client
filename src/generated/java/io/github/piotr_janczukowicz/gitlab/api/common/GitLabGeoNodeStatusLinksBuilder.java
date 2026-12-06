package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodeStatusLinksBuilder {

    private String self;
    private String node;

    private GitLabGeoNodeStatusLinksBuilder() {}

    public static GitLabGeoNodeStatusLinksBuilder builder() {
        return new GitLabGeoNodeStatusLinksBuilder();
    }

    public static GitLabGeoNodeStatusLinksBuilder builder(final GitLabGeoNodeStatusLinks from) {
        return new GitLabGeoNodeStatusLinksBuilder()
                .self(from.self())
                .node(from.node());
    }

    public GitLabGeoNodeStatusLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitLabGeoNodeStatusLinksBuilder node(final String node) {
        this.node = node;
        return this;
    }

    public GitLabGeoNodeStatusLinks build() {
        return new GitLabGeoNodeStatusLinks(self, node);
    }
}
