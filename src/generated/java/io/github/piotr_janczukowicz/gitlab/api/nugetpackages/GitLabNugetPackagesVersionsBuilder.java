package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetPackagesVersionsBuilder {

    private List<String> versions;

    private GitLabNugetPackagesVersionsBuilder() {}

    public static GitLabNugetPackagesVersionsBuilder builder() {
        return new GitLabNugetPackagesVersionsBuilder();
    }

    public static GitLabNugetPackagesVersionsBuilder builder(final GitLabNugetPackagesVersions from) {
        return new GitLabNugetPackagesVersionsBuilder()
                .versions(from.versions());
    }

    public GitLabNugetPackagesVersionsBuilder versions(final List<String> versions) {
        this.versions = versions;
        return this;
    }

    public GitLabNugetPackagesVersions build() {
        return new GitLabNugetPackagesVersions(versions);
    }
}
