package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoUploadPackDataBuilder {

    private String glId;
    private String primaryRepo;

    private GitLabGeoUploadPackDataBuilder() {}

    public static GitLabGeoUploadPackDataBuilder builder() {
        return new GitLabGeoUploadPackDataBuilder();
    }

    public static GitLabGeoUploadPackDataBuilder builder(final GitLabGeoUploadPackData from) {
        return new GitLabGeoUploadPackDataBuilder()
                .glId(from.glId())
                .primaryRepo(from.primaryRepo());
    }

    public GitLabGeoUploadPackDataBuilder glId(final String glId) {
        this.glId = glId;
        return this;
    }

    public GitLabGeoUploadPackDataBuilder primaryRepo(final String primaryRepo) {
        this.primaryRepo = primaryRepo;
        return this;
    }

    public GitLabGeoUploadPackData build() {
        return new GitLabGeoUploadPackData(glId, primaryRepo);
    }
}
