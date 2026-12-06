package io.github.piotr_janczukowicz.gitlab.api.agents;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder {

    private String url;
    private String clientCert;
    private String clientKey;
    private String caCert;
    private String tlsHost;

    private GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder() {}

    public static GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder builder() {
        return new GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder();
    }

    public static GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder builder(final GitLabProjectAgentsCreateUrlConfigurationPayload from) {
        return new GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder()
                .url(from.url())
                .clientCert(from.clientCert())
                .clientKey(from.clientKey())
                .caCert(from.caCert())
                .tlsHost(from.tlsHost());
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder clientCert(final String clientCert) {
        this.clientCert = clientCert;
        return this;
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder clientKey(final String clientKey) {
        this.clientKey = clientKey;
        return this;
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder caCert(final String caCert) {
        this.caCert = caCert;
        return this;
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder tlsHost(final String tlsHost) {
        this.tlsHost = tlsHost;
        return this;
    }

    public GitLabProjectAgentsCreateUrlConfigurationPayload build() {
        return new GitLabProjectAgentsCreateUrlConfigurationPayload(url, clientCert, clientKey, caCert, tlsHost);
    }
}
