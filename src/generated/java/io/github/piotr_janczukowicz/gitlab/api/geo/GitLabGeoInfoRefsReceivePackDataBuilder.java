package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoInfoRefsReceivePackDataBuilder {

    private String glId;
    private String primaryRepo;

    private GitLabGeoInfoRefsReceivePackDataBuilder() {}

    public static GitLabGeoInfoRefsReceivePackDataBuilder builder() {
        return new GitLabGeoInfoRefsReceivePackDataBuilder();
    }

    public static GitLabGeoInfoRefsReceivePackDataBuilder builder(final GitLabGeoInfoRefsReceivePackData from) {
        return new GitLabGeoInfoRefsReceivePackDataBuilder()
                .glId(from.glId())
                .primaryRepo(from.primaryRepo());
    }

    public GitLabGeoInfoRefsReceivePackDataBuilder glId(final String glId) {
        this.glId = glId;
        return this;
    }

    public GitLabGeoInfoRefsReceivePackDataBuilder primaryRepo(final String primaryRepo) {
        this.primaryRepo = primaryRepo;
        return this;
    }

    public GitLabGeoInfoRefsReceivePackData build() {
        return new GitLabGeoInfoRefsReceivePackData(glId, primaryRepo);
    }
}
