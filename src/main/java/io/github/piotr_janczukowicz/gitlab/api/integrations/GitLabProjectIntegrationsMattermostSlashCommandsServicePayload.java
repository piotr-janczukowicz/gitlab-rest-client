package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsMattermostSlashCommandsServicePayload(
        String token, @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsMattermostSlashCommandsServicePayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsMattermostSlashCommandsServicePayload[token=<redacted>, useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
