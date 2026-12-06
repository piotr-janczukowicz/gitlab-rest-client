package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;

    private GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder() {}

    public static GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder builder() {
        return new GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder();
    }

    public static GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder builder(final GitLabProjectClustersUpdatePlatformKubernetesAttributes from) {
        return new GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace());
    }

    public GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectClustersUpdatePlatformKubernetesAttributes build() {
        return new GitLabProjectClustersUpdatePlatformKubernetesAttributes(apiUrl, token, caCert, namespace);
    }
}
