package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoUploadPackPayloadBuilder {

    private String secretToken;
    private GitLabGeoUploadPackData data;
    private String output;

    private GitLabGeoUploadPackPayloadBuilder() {}

    public static GitLabGeoUploadPackPayloadBuilder builder() {
        return new GitLabGeoUploadPackPayloadBuilder();
    }

    public static GitLabGeoUploadPackPayloadBuilder builder(final GitLabGeoUploadPackPayload from) {
        return new GitLabGeoUploadPackPayloadBuilder()
                .secretToken(from.secretToken())
                .data(from.data())
                .output(from.output());
    }

    public GitLabGeoUploadPackPayloadBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGeoUploadPackPayloadBuilder data(final GitLabGeoUploadPackData data) {
        this.data = data;
        return this;
    }

    public GitLabGeoUploadPackPayloadBuilder output(final String output) {
        this.output = output;
        return this;
    }

    public GitLabGeoUploadPackPayload build() {
        return new GitLabGeoUploadPackPayload(secretToken, data, output);
    }
}
