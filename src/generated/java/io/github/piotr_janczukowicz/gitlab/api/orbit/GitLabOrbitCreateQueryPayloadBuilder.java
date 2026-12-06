package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabOrbitCreateQueryPayloadBuilder {

    private Map<String, Object> parameters;
    private GitLabOrbitCreateQueryResponseFormat responseFormat;
    private String sourceType;

    private GitLabOrbitCreateQueryPayloadBuilder() {}

    public static GitLabOrbitCreateQueryPayloadBuilder builder() {
        return new GitLabOrbitCreateQueryPayloadBuilder();
    }

    public static GitLabOrbitCreateQueryPayloadBuilder builder(final GitLabOrbitCreateQueryPayload from) {
        return new GitLabOrbitCreateQueryPayloadBuilder()
                .parameters(from.parameters())
                .responseFormat(from.responseFormat())
                .sourceType(from.sourceType());
    }

    public GitLabOrbitCreateQueryPayloadBuilder parameters(final Map<String, Object> parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitLabOrbitCreateQueryPayloadBuilder responseFormat(final GitLabOrbitCreateQueryResponseFormat responseFormat) {
        this.responseFormat = responseFormat;
        return this;
    }

    public GitLabOrbitCreateQueryPayloadBuilder sourceType(final String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabOrbitCreateQueryPayload build() {
        return new GitLabOrbitCreateQueryPayload(parameters, responseFormat, sourceType);
    }
}
