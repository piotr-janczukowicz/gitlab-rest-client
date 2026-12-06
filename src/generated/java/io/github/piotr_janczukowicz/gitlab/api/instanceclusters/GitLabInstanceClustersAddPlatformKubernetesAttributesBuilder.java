package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder {

    private String apiUrl;
    private String token;
    private String caCert;
    private String namespace;
    private GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType authorizationType;

    private GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder() {}

    public static GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder builder() {
        return new GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder();
    }

    public static GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder builder(final GitLabInstanceClustersAddPlatformKubernetesAttributes from) {
        return new GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder()
                .apiUrl(from.apiUrl())
                .token(from.token())
                .caCert(from.caCert())
                .namespace(from.namespace())
                .authorizationType(from.authorizationType());
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder authorizationType(final GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType authorizationType) {
        this.authorizationType = authorizationType;
        return this;
    }

    public GitLabInstanceClustersAddPlatformKubernetesAttributes build() {
        return new GitLabInstanceClustersAddPlatformKubernetesAttributes(apiUrl, token, caCert, namespace, authorizationType);
    }
}
