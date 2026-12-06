package io.github.piotr_janczukowicz.gitlab.api.metadata;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMetadataKasBuilder {

    private Boolean enabled;
    private String externalUrl;
    private String externalK8sProxyUrl;
    private String version;

    private GitLabMetadataKasBuilder() {}

    public static GitLabMetadataKasBuilder builder() {
        return new GitLabMetadataKasBuilder();
    }

    public static GitLabMetadataKasBuilder builder(final GitLabMetadataKas from) {
        return new GitLabMetadataKasBuilder()
                .enabled(from.enabled())
                .externalUrl(from.externalUrl())
                .externalK8sProxyUrl(from.externalK8sProxyUrl())
                .version(from.version());
    }

    public GitLabMetadataKasBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabMetadataKasBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabMetadataKasBuilder externalK8sProxyUrl(final String externalK8sProxyUrl) {
        this.externalK8sProxyUrl = externalK8sProxyUrl;
        return this;
    }

    public GitLabMetadataKasBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMetadataKas build() {
        return new GitLabMetadataKas(enabled, externalUrl, externalK8sProxyUrl, version);
    }
}
