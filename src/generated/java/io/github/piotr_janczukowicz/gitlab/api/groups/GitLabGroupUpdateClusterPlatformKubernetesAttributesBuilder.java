package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;

    private GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder() {}

    public static GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder builder() {
        return new GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder();
    }

    public static GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder builder(final GitLabGroupUpdateClusterPlatformKubernetesAttributes from) {
        return new GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace());
    }

    public GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabGroupUpdateClusterPlatformKubernetesAttributes build() {
        return new GitLabGroupUpdateClusterPlatformKubernetesAttributes(apiUrl, token, caCert, namespace);
    }
}
