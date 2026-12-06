package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsSquashTmPayload(
        String url,
        @Nullable String token,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsSquashTmPayload {
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupIntegrationsSquashTmPayload[url=" + url + ", token=<redacted>, issuesEvents=" + issuesEvents
                + ", confidentialIssuesEvents=" + confidentialIssuesEvents + ", useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
