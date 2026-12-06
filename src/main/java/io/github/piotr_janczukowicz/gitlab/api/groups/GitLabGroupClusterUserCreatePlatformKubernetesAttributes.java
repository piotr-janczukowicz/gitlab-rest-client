package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupClusterUserCreatePlatformKubernetesAttributes(
        String apiUrl,
        String token,
        @Nullable String caCert,
        @Nullable String namespace,
        @Nullable GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType authorizationType) {
    public GitLabGroupClusterUserCreatePlatformKubernetesAttributes {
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
        return "GitLabGroupClusterUserCreatePlatformKubernetesAttributes[apiUrl=" + apiUrl
                + ", token=<redacted>, caCert=" + caCert + ", namespace=" + namespace + ", authorizationType="
                + authorizationType + "]";
    }
}
