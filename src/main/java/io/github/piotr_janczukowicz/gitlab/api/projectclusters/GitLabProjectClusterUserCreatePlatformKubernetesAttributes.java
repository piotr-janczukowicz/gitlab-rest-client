package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectClusterUserCreatePlatformKubernetesAttributes(
        String apiUrl,
        String token,
        @Nullable String caCert,
        @Nullable String namespace,
        @Nullable GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType) {
    public GitLabProjectClusterUserCreatePlatformKubernetesAttributes {
        requireNonNull(apiUrl, "apiUrl");
        requireMinLength(apiUrl, 1, "apiUrl");
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectClusterUserCreatePlatformKubernetesAttributes[apiUrl=" + apiUrl
                + ", token=<redacted>, caCert=" + caCert + ", namespace=" + namespace + ", authorizationType="
                + authorizationType + "]";
    }
}
