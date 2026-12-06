package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoReceivePackDataBuilder {

    private String glId;
    private String primaryRepo;

    private GitLabGeoReceivePackDataBuilder() {}

    public static GitLabGeoReceivePackDataBuilder builder() {
        return new GitLabGeoReceivePackDataBuilder();
    }

    public static GitLabGeoReceivePackDataBuilder builder(final GitLabGeoReceivePackData from) {
        return new GitLabGeoReceivePackDataBuilder()
                .glId(from.glId())
                .primaryRepo(from.primaryRepo());
    }

    public GitLabGeoReceivePackDataBuilder glId(final String glId) {
        this.glId = glId;
        return this;
    }

    public GitLabGeoReceivePackDataBuilder primaryRepo(final String primaryRepo) {
        this.primaryRepo = primaryRepo;
        return this;
    }

    public GitLabGeoReceivePackData build() {
        return new GitLabGeoReceivePackData(glId, primaryRepo);
    }
}
