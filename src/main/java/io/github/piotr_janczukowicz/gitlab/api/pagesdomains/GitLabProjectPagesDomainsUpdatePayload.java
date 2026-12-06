package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPagesDomainsUpdatePayload(
        @Nullable String certificate,
        @Nullable String key,
        @Nullable Boolean autoSslEnabled) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code key} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectPagesDomainsUpdatePayload[certificate=" + certificate + ", key=<redacted>, autoSslEnabled="
                + autoSslEnabled + "]";
    }
}
