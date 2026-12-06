package io.github.piotr_janczukowicz.gitlab.api.agents;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterAgentUrlConfiguration(
        @Nullable Long id,
        @Nullable Long agentId,
        @Nullable String url,
        @Nullable String publicKey,
        @Nullable String clientCert,
        @Nullable String caCert,
        @Nullable String tlsHost) {}
