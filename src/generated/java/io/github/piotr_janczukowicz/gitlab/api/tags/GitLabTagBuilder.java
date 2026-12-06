package io.github.piotr_janczukowicz.gitlab.api.tags;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCommit;
import java.time.Instant;

@Generated
public final class GitLabTagBuilder {

    private String name;
    private String message;
    private String target;
    private GitLabCommit commit;
    private GitLabTagRelease release;
    private Boolean isProtected;
    private Instant createdAt;

    private GitLabTagBuilder() {}

    public static GitLabTagBuilder builder() {
        return new GitLabTagBuilder();
    }

    public static GitLabTagBuilder builder(final GitLabTag from) {
        return new GitLabTagBuilder()
                .name(from.name())
                .message(from.message())
                .target(from.target())
                .commit(from.commit())
                .release(from.release())
                .isProtected(from.isProtected())
                .createdAt(from.createdAt());
    }

    public GitLabTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabTagBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabTagBuilder target(final String target) {
        this.target = target;
        return this;
    }

    public GitLabTagBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabTagBuilder release(final GitLabTagRelease release) {
        this.release = release;
        return this;
    }

    public GitLabTagBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabTagBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabTag build() {
        return new GitLabTag(name, message, target, commit, release, isProtected, createdAt);
    }
}
