package io.github.piotr_janczukowicz.gitlab.api.pagessettings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPagesProjectSettingsBuilder {

    private String url;
    private List<GitLabPagesDeployments> deployments;
    private Boolean isUniqueDomainEnabled;
    private Boolean forceHttps;
    private String pagesPrimaryDomain;

    private GitLabPagesProjectSettingsBuilder() {}

    public static GitLabPagesProjectSettingsBuilder builder() {
        return new GitLabPagesProjectSettingsBuilder();
    }

    public static GitLabPagesProjectSettingsBuilder builder(final GitLabPagesProjectSettings from) {
        return new GitLabPagesProjectSettingsBuilder()
                .url(from.url())
                .deployments(from.deployments())
                .isUniqueDomainEnabled(from.isUniqueDomainEnabled())
                .forceHttps(from.forceHttps())
                .pagesPrimaryDomain(from.pagesPrimaryDomain());
    }

    public GitLabPagesProjectSettingsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabPagesProjectSettingsBuilder deployments(final List<GitLabPagesDeployments> deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitLabPagesProjectSettingsBuilder isUniqueDomainEnabled(final Boolean isUniqueDomainEnabled) {
        this.isUniqueDomainEnabled = isUniqueDomainEnabled;
        return this;
    }

    public GitLabPagesProjectSettingsBuilder forceHttps(final Boolean forceHttps) {
        this.forceHttps = forceHttps;
        return this;
    }

    public GitLabPagesProjectSettingsBuilder pagesPrimaryDomain(final String pagesPrimaryDomain) {
        this.pagesPrimaryDomain = pagesPrimaryDomain;
        return this;
    }

    public GitLabPagesProjectSettings build() {
        return new GitLabPagesProjectSettings(url, deployments, isUniqueDomainEnabled, forceHttps, pagesPrimaryDomain);
    }
}
