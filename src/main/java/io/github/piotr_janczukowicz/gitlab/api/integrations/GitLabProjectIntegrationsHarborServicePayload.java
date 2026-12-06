package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsHarborServicePayload(
        String url,
        String projectName,
        String username,
        String password,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsHarborServicePayload {
        requireNonNull(url, "url");
        requireNonNull(projectName, "projectName");
        requireNonNull(username, "username");
        requireNonNull(password, "password");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsHarborServicePayload[url=" + url + ", projectName=" + projectName
                + ", username=" + username + ", password=<redacted>, useInheritedSettings=" + useInheritedSettings
                + "]";
    }
}
