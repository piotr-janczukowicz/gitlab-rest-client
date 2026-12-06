package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;
    private GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType;

    private GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder() {}

    public static GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder() {
        return new GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder();
    }

    public static GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder builder(final GitLabGroupClusterUserCreatePlatformKubernetesAttributes from) {
        return new GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace())
                .authorizationType(from.authorizationType());
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder authorizationType(final GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType) {
        this.authorizationType = authorizationType;
        return this;
    }

    public GitLabGroupClusterUserCreatePlatformKubernetesAttributes build() {
        return new GitLabGroupClusterUserCreatePlatformKubernetesAttributes(apiUrl, token, caCert, namespace, authorizationType);
    }
}
