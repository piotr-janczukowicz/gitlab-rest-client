package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoInfoRefsUploadPackPayloadBuilder {

    private String secretToken;
    private GitLabGeoInfoRefsUploadPackData data;

    private GitLabGeoInfoRefsUploadPackPayloadBuilder() {}

    public static GitLabGeoInfoRefsUploadPackPayloadBuilder builder() {
        return new GitLabGeoInfoRefsUploadPackPayloadBuilder();
    }

    public static GitLabGeoInfoRefsUploadPackPayloadBuilder builder(final GitLabGeoInfoRefsUploadPackPayload from) {
        return new GitLabGeoInfoRefsUploadPackPayloadBuilder()
                .secretToken(from.secretToken())
                .data(from.data());
    }

    public GitLabGeoInfoRefsUploadPackPayloadBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGeoInfoRefsUploadPackPayloadBuilder data(final GitLabGeoInfoRefsUploadPackData data) {
        this.data = data;
        return this;
    }

    public GitLabGeoInfoRefsUploadPackPayload build() {
        return new GitLabGeoInfoRefsUploadPackPayload(secretToken, data);
    }
}
