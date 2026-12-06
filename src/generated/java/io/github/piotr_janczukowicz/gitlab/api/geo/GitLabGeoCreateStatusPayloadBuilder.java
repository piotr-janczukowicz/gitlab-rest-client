package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGeoCreateStatusPayloadBuilder {

    private GitLabGeoCreateStatusData data;

    private GitLabGeoCreateStatusPayloadBuilder() {}

    public static GitLabGeoCreateStatusPayloadBuilder builder() {
        return new GitLabGeoCreateStatusPayloadBuilder();
    }

    public static GitLabGeoCreateStatusPayloadBuilder builder(final GitLabGeoCreateStatusPayload from) {
        return new GitLabGeoCreateStatusPayloadBuilder()
                .data(from.data());
    }

    public GitLabGeoCreateStatusPayloadBuilder data(final GitLabGeoCreateStatusData data) {
        this.data = data;
        return this;
    }

    public GitLabGeoCreateStatusPayload build() {
        return new GitLabGeoCreateStatusPayload(data);
    }
}
