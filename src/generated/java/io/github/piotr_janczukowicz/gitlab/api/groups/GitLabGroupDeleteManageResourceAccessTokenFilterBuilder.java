package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabGroupDeleteManageResourceAccessTokenFilterBuilder {

    private LocalDate expiresAt;

    private GitLabGroupDeleteManageResourceAccessTokenFilterBuilder() {}

    public static GitLabGroupDeleteManageResourceAccessTokenFilterBuilder builder() {
        return new GitLabGroupDeleteManageResourceAccessTokenFilterBuilder();
    }

    public static GitLabGroupDeleteManageResourceAccessTokenFilterBuilder builder(final GitLabGroupDeleteManageResourceAccessTokenFilter from) {
        return new GitLabGroupDeleteManageResourceAccessTokenFilterBuilder()
                .expiresAt(from.expiresAt());
    }

    public GitLabGroupDeleteManageResourceAccessTokenFilterBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupDeleteManageResourceAccessTokenFilter build() {
        return new GitLabGroupDeleteManageResourceAccessTokenFilter(expiresAt);
    }
}
