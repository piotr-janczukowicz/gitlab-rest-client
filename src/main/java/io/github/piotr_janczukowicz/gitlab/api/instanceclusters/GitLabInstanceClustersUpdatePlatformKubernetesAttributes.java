package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceClustersUpdatePlatformKubernetesAttributes(
        @Nullable String apiUrl,
        @Nullable String token,
        @Nullable String caCert,
        @Nullable String namespace) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceClustersUpdatePlatformKubernetesAttributes[apiUrl=" + apiUrl
                + ", token=<redacted>, caCert=" + caCert + ", namespace=" + namespace + "]";
    }
}
