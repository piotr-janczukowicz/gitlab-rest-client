package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;
    private GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType;

    private GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder() {}

    public static GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder() {
        return new GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder();
    }

    public static GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder builder(final GitLabProjectClusterUserCreatePlatformKubernetesAttributes from) {
        return new GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace())
                .authorizationType(from.authorizationType());
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder authorizationType(final GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType) {
        this.authorizationType = authorizationType;
        return this;
    }

    public GitLabProjectClusterUserCreatePlatformKubernetesAttributes build() {
        return new GitLabProjectClusterUserCreatePlatformKubernetesAttributes(apiUrl, token, caCert, namespace, authorizationType);
    }
}
