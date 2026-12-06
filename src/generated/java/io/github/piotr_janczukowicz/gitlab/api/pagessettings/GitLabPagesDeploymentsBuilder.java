package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPagesDeploymentsBuilder {

    private Instant createdAt;
    private String url;
    private String pathPrefix;
    private String rootDirectory;

    private GitLabPagesDeploymentsBuilder() {}

    public static GitLabPagesDeploymentsBuilder builder() {
        return new GitLabPagesDeploymentsBuilder();
    }

    public static GitLabPagesDeploymentsBuilder builder(final GitLabPagesDeployments from) {
        return new GitLabPagesDeploymentsBuilder()
                .createdAt(from.createdAt())
                .url(from.url())
                .pathPrefix(from.pathPrefix())
                .rootDirectory(from.rootDirectory());
    }

    public GitLabPagesDeploymentsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPagesDeploymentsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabPagesDeploymentsBuilder pathPrefix(final String pathPrefix) {
        this.pathPrefix = pathPrefix;
        return this;
    }

    public GitLabPagesDeploymentsBuilder rootDirectory(final String rootDirectory) {
        this.rootDirectory = rootDirectory;
        return this;
    }

    public GitLabPagesDeployments build() {
        return new GitLabPagesDeployments(createdAt, url, pathPrefix, rootDirectory);
    }
}
