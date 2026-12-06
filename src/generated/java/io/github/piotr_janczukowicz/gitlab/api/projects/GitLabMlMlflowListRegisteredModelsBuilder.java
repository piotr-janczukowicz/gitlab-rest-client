package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMlMlflowListRegisteredModelsBuilder {

    private List<GitLabMlMlflowRegisteredModel> registeredModels;
    private String nextPageToken;

    private GitLabMlMlflowListRegisteredModelsBuilder() {}

    public static GitLabMlMlflowListRegisteredModelsBuilder builder() {
        return new GitLabMlMlflowListRegisteredModelsBuilder();
    }

    public static GitLabMlMlflowListRegisteredModelsBuilder builder(final GitLabMlMlflowListRegisteredModels from) {
        return new GitLabMlMlflowListRegisteredModelsBuilder()
                .registeredModels(from.registeredModels())
                .nextPageToken(from.nextPageToken());
    }

    public GitLabMlMlflowListRegisteredModelsBuilder registeredModels(final List<GitLabMlMlflowRegisteredModel> registeredModels) {
        this.registeredModels = registeredModels;
        return this;
    }

    public GitLabMlMlflowListRegisteredModelsBuilder nextPageToken(final String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }

    public GitLabMlMlflowListRegisteredModels build() {
        return new GitLabMlMlflowListRegisteredModels(registeredModels, nextPageToken);
    }
}
