package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersDeleteManagerFilterBuilder {

    private String token;
    private String systemId;

    private GitLabInstanceRunnersDeleteManagerFilterBuilder() {}

    public static GitLabInstanceRunnersDeleteManagerFilterBuilder builder() {
        return new GitLabInstanceRunnersDeleteManagerFilterBuilder();
    }

    public static GitLabInstanceRunnersDeleteManagerFilterBuilder builder(final GitLabInstanceRunnersDeleteManagerFilter from) {
        return new GitLabInstanceRunnersDeleteManagerFilterBuilder()
                .token(from.token())
                .systemId(from.systemId());
    }

    public GitLabInstanceRunnersDeleteManagerFilterBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersDeleteManagerFilterBuilder systemId(final String systemId) {
        this.systemId = systemId;
        return this;
    }

    public GitLabInstanceRunnersDeleteManagerFilter build() {
        return new GitLabInstanceRunnersDeleteManagerFilter(token, systemId);
    }
}
