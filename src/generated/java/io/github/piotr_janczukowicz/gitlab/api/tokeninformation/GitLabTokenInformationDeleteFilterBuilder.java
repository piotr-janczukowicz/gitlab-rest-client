package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTokenInformationDeleteFilterBuilder {

    private String token;

    private GitLabTokenInformationDeleteFilterBuilder() {}

    public static GitLabTokenInformationDeleteFilterBuilder builder() {
        return new GitLabTokenInformationDeleteFilterBuilder();
    }

    public static GitLabTokenInformationDeleteFilterBuilder builder(final GitLabTokenInformationDeleteFilter from) {
        return new GitLabTokenInformationDeleteFilterBuilder()
                .token(from.token());
    }

    public GitLabTokenInformationDeleteFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabTokenInformationDeleteFilter build() {
        return new GitLabTokenInformationDeleteFilter(token);
    }
}
