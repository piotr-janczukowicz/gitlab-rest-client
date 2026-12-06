package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoCreateFailuresPayloadBuilder {

    private long geoNodeId;
    private List<GitLabGeoCreateFailure> failures;

    private GitLabGeoCreateFailuresPayloadBuilder() {}

    public static GitLabGeoCreateFailuresPayloadBuilder builder() {
        return new GitLabGeoCreateFailuresPayloadBuilder();
    }

    public static GitLabGeoCreateFailuresPayloadBuilder builder(final GitLabGeoCreateFailuresPayload from) {
        return new GitLabGeoCreateFailuresPayloadBuilder()
                .geoNodeId(from.geoNodeId())
                .failures(from.failures());
    }

    public GitLabGeoCreateFailuresPayloadBuilder geoNodeId(final long geoNodeId) {
        this.geoNodeId = geoNodeId;
        return this;
    }

    public GitLabGeoCreateFailuresPayloadBuilder failures(final List<GitLabGeoCreateFailure> failures) {
        this.failures = failures;
        return this;
    }

    public GitLabGeoCreateFailuresPayload build() {
        return new GitLabGeoCreateFailuresPayload(geoNodeId, failures);
    }
}
