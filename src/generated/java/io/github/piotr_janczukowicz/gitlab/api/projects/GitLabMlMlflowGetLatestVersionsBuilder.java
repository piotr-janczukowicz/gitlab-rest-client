package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowGetLatestVersionsBuilder {

    private List<GitLabMlMlflowModelVersion> modelVersions;

    private GitLabMlMlflowGetLatestVersionsBuilder() {}

    public static GitLabMlMlflowGetLatestVersionsBuilder builder() {
        return new GitLabMlMlflowGetLatestVersionsBuilder();
    }

    public static GitLabMlMlflowGetLatestVersionsBuilder builder(final GitLabMlMlflowGetLatestVersions from) {
        return new GitLabMlMlflowGetLatestVersionsBuilder()
                .modelVersions(from.modelVersions());
    }

    public GitLabMlMlflowGetLatestVersionsBuilder modelVersions(final List<GitLabMlMlflowModelVersion> modelVersions) {
        this.modelVersions = modelVersions;
        return this;
    }

    public GitLabMlMlflowGetLatestVersions build() {
        return new GitLabMlMlflowGetLatestVersions(modelVersions);
    }
}
