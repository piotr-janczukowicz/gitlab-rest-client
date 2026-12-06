package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrbitContextPayloadBuilder {

    private List<String> tokens;
    private Boolean expand;
    private GitLabOrbitContextResponseFormat responseFormat;

    private GitLabOrbitContextPayloadBuilder() {}

    public static GitLabOrbitContextPayloadBuilder builder() {
        return new GitLabOrbitContextPayloadBuilder();
    }

    public static GitLabOrbitContextPayloadBuilder builder(final GitLabOrbitContextPayload from) {
        return new GitLabOrbitContextPayloadBuilder()
                .tokens(from.tokens())
                .expand(from.expand())
                .responseFormat(from.responseFormat());
    }

    public GitLabOrbitContextPayloadBuilder tokens(final List<String> tokens) {
        this.tokens = tokens;
        return this;
    }

    public GitLabOrbitContextPayloadBuilder expand(final Boolean expand) {
        this.expand = expand;
        return this;
    }

    public GitLabOrbitContextPayloadBuilder responseFormat(final GitLabOrbitContextResponseFormat responseFormat) {
        this.responseFormat = responseFormat;
        return this;
    }

    public GitLabOrbitContextPayload build() {
        return new GitLabOrbitContextPayload(tokens, expand, responseFormat);
    }
}
