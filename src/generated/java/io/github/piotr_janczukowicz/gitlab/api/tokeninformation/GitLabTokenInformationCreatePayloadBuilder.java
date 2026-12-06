package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTokenInformationCreatePayloadBuilder {

    private String token;

    private GitLabTokenInformationCreatePayloadBuilder() {}

    public static GitLabTokenInformationCreatePayloadBuilder builder() {
        return new GitLabTokenInformationCreatePayloadBuilder();
    }

    public static GitLabTokenInformationCreatePayloadBuilder builder(final GitLabTokenInformationCreatePayload from) {
        return new GitLabTokenInformationCreatePayloadBuilder()
                .token(from.token());
    }

    public GitLabTokenInformationCreatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabTokenInformationCreatePayload build() {
        return new GitLabTokenInformationCreatePayload(token);
    }
}
