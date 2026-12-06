package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoNodesGetStatusFilterBuilder {

    private Boolean refresh;

    private GitLabGeoNodesGetStatusFilterBuilder() {}

    public static GitLabGeoNodesGetStatusFilterBuilder builder() {
        return new GitLabGeoNodesGetStatusFilterBuilder();
    }

    public static GitLabGeoNodesGetStatusFilterBuilder builder(final GitLabGeoNodesGetStatusFilter from) {
        return new GitLabGeoNodesGetStatusFilterBuilder()
                .refresh(from.refresh());
    }

    public GitLabGeoNodesGetStatusFilterBuilder refresh(final Boolean refresh) {
        this.refresh = refresh;
        return this;
    }

    public GitLabGeoNodesGetStatusFilter build() {
        return new GitLabGeoNodesGetStatusFilter(refresh);
    }
}
