package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPagesDomainsCreatePayload(
        String domain,

        @Nullable String certificate,
        @Nullable String key,
        @Nullable Boolean autoSslEnabled,
        @Nullable String userProvidedCertificate,
        @Nullable String userProvidedKey) {
    public GitLabProjectPagesDomainsCreatePayload {
        requireNonNull(domain, "domain");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code key}, {@code userProvidedKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectPagesDomainsCreatePayload[domain=" + domain + ", certificate=" + certificate
                + ", key=<redacted>, autoSslEnabled=" + autoSslEnabled + ", userProvidedCertificate="
                + userProvidedCertificate + ", userProvidedKey=<redacted>]";
    }
}
