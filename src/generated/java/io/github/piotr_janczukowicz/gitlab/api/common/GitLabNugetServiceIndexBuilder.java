package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabNugetServiceIndexBuilder {

    private String version;
    private List<Map<String, Object>> resources;

    private GitLabNugetServiceIndexBuilder() {}

    public static GitLabNugetServiceIndexBuilder builder() {
        return new GitLabNugetServiceIndexBuilder();
    }

    public static GitLabNugetServiceIndexBuilder builder(final GitLabNugetServiceIndex from) {
        return new GitLabNugetServiceIndexBuilder()
                .version(from.version())
                .resources(from.resources());
    }

    public GitLabNugetServiceIndexBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabNugetServiceIndexBuilder resources(final List<Map<String, Object>> resources) {
        this.resources = resources;
        return this;
    }

    public GitLabNugetServiceIndex build() {
        return new GitLabNugetServiceIndex(version, resources);
    }
}
