package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRepositoriesCallArchiveFilterBuilder {

    private String sha;
    private GitLabProjectRepositoriesCallArchiveRefType refType;
    private String format;
    private String path;
    private Boolean includeLfsBlobs;
    private List<String> excludePaths;

    private GitLabProjectRepositoriesCallArchiveFilterBuilder() {}

    public static GitLabProjectRepositoriesCallArchiveFilterBuilder builder() {
        return new GitLabProjectRepositoriesCallArchiveFilterBuilder();
    }

    public static GitLabProjectRepositoriesCallArchiveFilterBuilder builder(final GitLabProjectRepositoriesCallArchiveFilter from) {
        return new GitLabProjectRepositoriesCallArchiveFilterBuilder()
                .sha(from.sha())
                .refType(from.refType())
                .format(from.format())
                .path(from.path())
                .includeLfsBlobs(from.includeLfsBlobs())
                .excludePaths(from.excludePaths());
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder refType(final GitLabProjectRepositoriesCallArchiveRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder format(final String format) {
        this.format = format;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder includeLfsBlobs(final Boolean includeLfsBlobs) {
        this.includeLfsBlobs = includeLfsBlobs;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilterBuilder excludePaths(final List<String> excludePaths) {
        this.excludePaths = excludePaths;
        return this;
    }

    public GitLabProjectRepositoriesCallArchiveFilter build() {
        return new GitLabProjectRepositoriesCallArchiveFilter(sha, refType, format, path, includeLfsBlobs, excludePaths);
    }
}
