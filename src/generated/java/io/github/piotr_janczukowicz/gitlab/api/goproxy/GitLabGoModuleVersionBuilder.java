package io.github.piotr_janczukowicz.gitlab.api.goproxy;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoModuleVersionBuilder {

    private String version;
    private String time;

    private GitLabGoModuleVersionBuilder() {}

    public static GitLabGoModuleVersionBuilder builder() {
        return new GitLabGoModuleVersionBuilder();
    }

    public static GitLabGoModuleVersionBuilder builder(final GitLabGoModuleVersion from) {
        return new GitLabGoModuleVersionBuilder()
                .version(from.version())
                .time(from.time());
    }

    public GitLabGoModuleVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabGoModuleVersionBuilder time(final String time) {
        this.time = time;
        return this;
    }

    public GitLabGoModuleVersion build() {
        return new GitLabGoModuleVersion(version, time);
    }
}
