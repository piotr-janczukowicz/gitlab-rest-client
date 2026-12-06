package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabChangedPathBuilder {

    private String status;
    private String path;
    private String oldPath;
    private String oldMode;
    private String newMode;

    private GitLabChangedPathBuilder() {}

    public static GitLabChangedPathBuilder builder() {
        return new GitLabChangedPathBuilder();
    }

    public static GitLabChangedPathBuilder builder(final GitLabChangedPath from) {
        return new GitLabChangedPathBuilder()
                .status(from.status())
                .path(from.path())
                .oldPath(from.oldPath())
                .oldMode(from.oldMode())
                .newMode(from.newMode());
    }

    public GitLabChangedPathBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabChangedPathBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabChangedPathBuilder oldPath(final String oldPath) {
        this.oldPath = oldPath;
        return this;
    }

    public GitLabChangedPathBuilder oldMode(final String oldMode) {
        this.oldMode = oldMode;
        return this;
    }

    public GitLabChangedPathBuilder newMode(final String newMode) {
        this.newMode = newMode;
        return this;
    }

    public GitLabChangedPath build() {
        return new GitLabChangedPath(status, path, oldPath, oldMode, newMode);
    }
}
