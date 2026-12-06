package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitQueryPayloadBuilder {

    private String query;
    private GitLabOrbitQueryResponseFormat responseFormat;
    private String sourceType;

    private GitLabOrbitQueryPayloadBuilder() {}

    public static GitLabOrbitQueryPayloadBuilder builder() {
        return new GitLabOrbitQueryPayloadBuilder();
    }

    public static GitLabOrbitQueryPayloadBuilder builder(final GitLabOrbitQueryPayload from) {
        return new GitLabOrbitQueryPayloadBuilder()
                .query(from.query())
                .responseFormat(from.responseFormat())
                .sourceType(from.sourceType());
    }

    public GitLabOrbitQueryPayloadBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabOrbitQueryPayloadBuilder responseFormat(final GitLabOrbitQueryResponseFormat responseFormat) {
        this.responseFormat = responseFormat;
        return this;
    }

    public GitLabOrbitQueryPayloadBuilder sourceType(final String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabOrbitQueryPayload build() {
        return new GitLabOrbitQueryPayload(query, responseFormat, sourceType);
    }
}
