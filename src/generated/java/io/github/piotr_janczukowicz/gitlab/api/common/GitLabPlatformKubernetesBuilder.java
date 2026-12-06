package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPlatformKubernetesBuilder {

    private String apiUrl;
    private String namespace;
    private String authorizationType;
    private String caCert;

    private GitLabPlatformKubernetesBuilder() {}

    public static GitLabPlatformKubernetesBuilder builder() {
        return new GitLabPlatformKubernetesBuilder();
    }

    public static GitLabPlatformKubernetesBuilder builder(final GitLabPlatformKubernetes from) {
        return new GitLabPlatformKubernetesBuilder()
                .apiUrl(from.apiUrl())
                .namespace(from.namespace())
                .authorizationType(from.authorizationType())
                .caCert(from.caCert());
    }

    public GitLabPlatformKubernetesBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitLabPlatformKubernetesBuilder namespace(final String namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabPlatformKubernetesBuilder authorizationType(final String authorizationType) {
        this.authorizationType = authorizationType;
        return this;
    }

    public GitLabPlatformKubernetesBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabPlatformKubernetes build() {
        return new GitLabPlatformKubernetes(apiUrl, namespace, authorizationType, caCert);
    }
}
