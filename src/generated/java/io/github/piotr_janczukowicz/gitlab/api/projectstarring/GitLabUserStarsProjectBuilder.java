package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabUserStarsProjectBuilder {

    private Instant starredSince;
    private GitLabUserBasic user;

    private GitLabUserStarsProjectBuilder() {}

    public static GitLabUserStarsProjectBuilder builder() {
        return new GitLabUserStarsProjectBuilder();
    }

    public static GitLabUserStarsProjectBuilder builder(final GitLabUserStarsProject from) {
        return new GitLabUserStarsProjectBuilder()
                .starredSince(from.starredSince())
                .user(from.user());
    }

    public GitLabUserStarsProjectBuilder starredSince(final Instant starredSince) {
        this.starredSince = starredSince;
        return this;
    }

    public GitLabUserStarsProjectBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabUserStarsProject build() {
        return new GitLabUserStarsProject(starredSince, user);
    }
}
