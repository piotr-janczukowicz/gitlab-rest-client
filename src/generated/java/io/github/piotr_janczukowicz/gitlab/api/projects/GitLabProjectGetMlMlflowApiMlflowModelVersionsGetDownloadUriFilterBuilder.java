package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder {

    private String name;
    private int version;

    private GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder() {}

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder builder() {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder();
    }

    public static GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder builder(final GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter from) {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder()
                .name(from.name())
                .version(from.version());
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilterBuilder version(final int version) {
        this.version = version;
        return this;
    }

    public GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter build() {
        return new GitLabProjectGetMlMlflowApiMlflowModelVersionsGetDownloadUriFilter(name, version);
    }
}
