package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoInfoRefsUploadPackDataBuilder {

    private String glId;
    private String primaryRepo;

    private GitLabGeoInfoRefsUploadPackDataBuilder() {}

    public static GitLabGeoInfoRefsUploadPackDataBuilder builder() {
        return new GitLabGeoInfoRefsUploadPackDataBuilder();
    }

    public static GitLabGeoInfoRefsUploadPackDataBuilder builder(final GitLabGeoInfoRefsUploadPackData from) {
        return new GitLabGeoInfoRefsUploadPackDataBuilder()
                .glId(from.glId())
                .primaryRepo(from.primaryRepo());
    }

    public GitLabGeoInfoRefsUploadPackDataBuilder glId(final String glId) {
        this.glId = glId;
        return this;
    }

    public GitLabGeoInfoRefsUploadPackDataBuilder primaryRepo(final String primaryRepo) {
        this.primaryRepo = primaryRepo;
        return this;
    }

    public GitLabGeoInfoRefsUploadPackData build() {
        return new GitLabGeoInfoRefsUploadPackData(glId, primaryRepo);
    }
}
