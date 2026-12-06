package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabClusterAgentUrlConfigurationBuilder {

    private Long id;
    private Long agentId;
    private String url;
    private String publicKey;
    private String clientCert;
    private String caCert;
    private String tlsHost;

    private GitLabClusterAgentUrlConfigurationBuilder() {}

    public static GitLabClusterAgentUrlConfigurationBuilder builder() {
        return new GitLabClusterAgentUrlConfigurationBuilder();
    }

    public static GitLabClusterAgentUrlConfigurationBuilder builder(final GitLabClusterAgentUrlConfiguration from) {
        return new GitLabClusterAgentUrlConfigurationBuilder()
                .id(from.id())
                .agentId(from.agentId())
                .url(from.url())
                .publicKey(from.publicKey())
                .clientCert(from.clientCert())
                .caCert(from.caCert())
                .tlsHost(from.tlsHost());
    }

    public GitLabClusterAgentUrlConfigurationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder agentId(final Long agentId) {
        this.agentId = agentId;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder clientCert(final String clientCert) {
        this.clientCert = clientCert;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabClusterAgentUrlConfigurationBuilder tlsHost(final String tlsHost) {
        this.tlsHost = tlsHost;
        return this;
    }

    public GitLabClusterAgentUrlConfiguration build() {
        return new GitLabClusterAgentUrlConfiguration(id, agentId, url, publicKey, clientCert, caCert, tlsHost);
    }
}
