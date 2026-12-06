package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoReceivePackPayloadBuilder {

    private String secretToken;
    private GitLabGeoReceivePackData data;
    private String output;

    private GitLabGeoReceivePackPayloadBuilder() {}

    public static GitLabGeoReceivePackPayloadBuilder builder() {
        return new GitLabGeoReceivePackPayloadBuilder();
    }

    public static GitLabGeoReceivePackPayloadBuilder builder(final GitLabGeoReceivePackPayload from) {
        return new GitLabGeoReceivePackPayloadBuilder()
                .secretToken(from.secretToken())
                .data(from.data())
                .output(from.output());
    }

    public GitLabGeoReceivePackPayloadBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGeoReceivePackPayloadBuilder data(final GitLabGeoReceivePackData data) {
        this.data = data;
        return this;
    }

    public GitLabGeoReceivePackPayloadBuilder output(final String output) {
        this.output = output;
        return this;
    }

    public GitLabGeoReceivePackPayload build() {
        return new GitLabGeoReceivePackPayload(secretToken, data, output);
    }
}
