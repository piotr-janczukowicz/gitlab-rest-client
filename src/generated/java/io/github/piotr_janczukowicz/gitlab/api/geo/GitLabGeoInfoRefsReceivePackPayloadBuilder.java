package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoInfoRefsReceivePackPayloadBuilder {

    private String secretToken;
    private GitLabGeoInfoRefsReceivePackData data;

    private GitLabGeoInfoRefsReceivePackPayloadBuilder() {}

    public static GitLabGeoInfoRefsReceivePackPayloadBuilder builder() {
        return new GitLabGeoInfoRefsReceivePackPayloadBuilder();
    }

    public static GitLabGeoInfoRefsReceivePackPayloadBuilder builder(final GitLabGeoInfoRefsReceivePackPayload from) {
        return new GitLabGeoInfoRefsReceivePackPayloadBuilder()
                .secretToken(from.secretToken())
                .data(from.data());
    }

    public GitLabGeoInfoRefsReceivePackPayloadBuilder secretToken(final String secretToken) {
        this.secretToken = secretToken;
        return this;
    }

    public GitLabGeoInfoRefsReceivePackPayloadBuilder data(final GitLabGeoInfoRefsReceivePackData data) {
        this.data = data;
        return this;
    }

    public GitLabGeoInfoRefsReceivePackPayload build() {
        return new GitLabGeoInfoRefsReceivePackPayload(secretToken, data);
    }
}
