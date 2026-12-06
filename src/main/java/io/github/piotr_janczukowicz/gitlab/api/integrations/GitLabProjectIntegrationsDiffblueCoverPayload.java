package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsDiffblueCoverPayload(
        String diffblueLicenseKey,
        String diffblueAccessTokenName,
        String diffblueAccessTokenSecret,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsDiffblueCoverPayload {
        requireNonNull(diffblueLicenseKey, "diffblueLicenseKey");
        requireNonNull(diffblueAccessTokenName, "diffblueAccessTokenName");
        requireNonNull(diffblueAccessTokenSecret, "diffblueAccessTokenSecret");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code diffblueAccessTokenSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsDiffblueCoverPayload[diffblueLicenseKey=" + diffblueLicenseKey
                + ", diffblueAccessTokenName=" + diffblueAccessTokenName
                + ", diffblueAccessTokenSecret=<redacted>, useInheritedSettings=" + useInheritedSettings + "]";
    }
}
