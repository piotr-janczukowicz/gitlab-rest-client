package io.github.piotr_janczukowicz.gitlab.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAgentsCreateUrlConfigurationPayload(
        String url,
        @Nullable String clientCert,
        @Nullable String clientKey,
        @Nullable String caCert,
        @Nullable String tlsHost) {
    public GitLabProjectAgentsCreateUrlConfigurationPayload {
        requireNonNull(url, "url");
        if ((clientCert == null) != (clientKey == null)) {
            throw new IllegalArgumentException("clientCert and clientKey must both be given or both be null");
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectAgentsCreateUrlConfigurationPayload[url=" + url + ", clientCert=" + clientCert
                + ", clientKey=<redacted>, caCert=" + caCert + ", tlsHost=" + tlsHost + "]";
    }
}
