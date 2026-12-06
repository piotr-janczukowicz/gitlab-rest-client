package io.github.piotr_janczukowicz.gitlab.api.geo;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabGeoCreateFailureBuilder {

    private String errorType;
    private String replicableName;
    private long replicableId;
    private int verificationRetryCount;
    private Map<String, Object> context;

    private GitLabGeoCreateFailureBuilder() {}

    public static GitLabGeoCreateFailureBuilder builder() {
        return new GitLabGeoCreateFailureBuilder();
    }

    public static GitLabGeoCreateFailureBuilder builder(final GitLabGeoCreateFailure from) {
        return new GitLabGeoCreateFailureBuilder()
                .errorType(from.errorType())
                .replicableName(from.replicableName())
                .replicableId(from.replicableId())
                .verificationRetryCount(from.verificationRetryCount())
                .context(from.context());
    }

    public GitLabGeoCreateFailureBuilder errorType(final String errorType) {
        this.errorType = errorType;
        return this;
    }

    public GitLabGeoCreateFailureBuilder replicableName(final String replicableName) {
        this.replicableName = replicableName;
        return this;
    }

    public GitLabGeoCreateFailureBuilder replicableId(final long replicableId) {
        this.replicableId = replicableId;
        return this;
    }

    public GitLabGeoCreateFailureBuilder verificationRetryCount(final int verificationRetryCount) {
        this.verificationRetryCount = verificationRetryCount;
        return this;
    }

    public GitLabGeoCreateFailureBuilder context(final Map<String, Object> context) {
        this.context = context;
        return this;
    }

    public GitLabGeoCreateFailure build() {
        return new GitLabGeoCreateFailure(errorType, replicableName, replicableId, verificationRetryCount, context);
    }
}
