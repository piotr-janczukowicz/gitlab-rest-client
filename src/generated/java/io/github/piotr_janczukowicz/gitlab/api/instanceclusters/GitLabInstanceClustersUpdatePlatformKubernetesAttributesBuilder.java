package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;

    private GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder() {}

    public static GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder builder() {
        return new GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder();
    }

    public static GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder builder(final GitLabInstanceClustersUpdatePlatformKubernetesAttributes from) {
        return new GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace());
    }

    public GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabInstanceClustersUpdatePlatformKubernetesAttributes build() {
        return new GitLabInstanceClustersUpdatePlatformKubernetesAttributes(apiUrl, token, caCert, namespace);
    }
}
