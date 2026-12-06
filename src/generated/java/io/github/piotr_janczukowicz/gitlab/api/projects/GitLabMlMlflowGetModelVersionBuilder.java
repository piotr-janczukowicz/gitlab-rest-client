package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowGetModelVersionBuilder {

    private GitLabMlMlflowModelVersion modelVersion;

    private GitLabMlMlflowGetModelVersionBuilder() {}

    public static GitLabMlMlflowGetModelVersionBuilder builder() {
        return new GitLabMlMlflowGetModelVersionBuilder();
    }

    public static GitLabMlMlflowGetModelVersionBuilder builder(final GitLabMlMlflowGetModelVersion from) {
        return new GitLabMlMlflowGetModelVersionBuilder()
                .modelVersion(from.modelVersion());
    }

    public GitLabMlMlflowGetModelVersionBuilder modelVersion(final GitLabMlMlflowModelVersion modelVersion) {
        this.modelVersion = modelVersion;
        return this;
    }

    public GitLabMlMlflowGetModelVersion build() {
        return new GitLabMlMlflowGetModelVersion(modelVersion);
    }
}
