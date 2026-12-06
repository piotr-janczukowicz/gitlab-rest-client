package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersDeleteFilterBuilder {

    private String token;

    private GitLabInstanceRunnersDeleteFilterBuilder() {}

    public static GitLabInstanceRunnersDeleteFilterBuilder builder() {
        return new GitLabInstanceRunnersDeleteFilterBuilder();
    }

    public static GitLabInstanceRunnersDeleteFilterBuilder builder(final GitLabInstanceRunnersDeleteFilter from) {
        return new GitLabInstanceRunnersDeleteFilterBuilder()
                .token(from.token());
    }

    public GitLabInstanceRunnersDeleteFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersDeleteFilter build() {
        return new GitLabInstanceRunnersDeleteFilter(token);
    }
}
