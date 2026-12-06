package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlMlflowGetDownloadBuilder {

    private String artifactUri;

    private GitLabMlMlflowGetDownloadBuilder() {}

    public static GitLabMlMlflowGetDownloadBuilder builder() {
        return new GitLabMlMlflowGetDownloadBuilder();
    }

    public static GitLabMlMlflowGetDownloadBuilder builder(final GitLabMlMlflowGetDownload from) {
        return new GitLabMlMlflowGetDownloadBuilder()
                .artifactUri(from.artifactUri());
    }

    public GitLabMlMlflowGetDownloadBuilder artifactUri(final String artifactUri) {
        this.artifactUri = artifactUri;
        return this;
    }

    public GitLabMlMlflowGetDownload build() {
        return new GitLabMlMlflowGetDownload(artifactUri);
    }
}
