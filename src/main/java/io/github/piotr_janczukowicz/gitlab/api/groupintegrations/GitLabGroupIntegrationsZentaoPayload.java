package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsZentaoPayload(
        String url,
        @Nullable String apiUrl,
        String apiToken,
        String zentaoProductXid,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsZentaoPayload {
        requireNonNull(url, "url");
        requireNonNull(apiToken, "apiToken");
        requireNonNull(zentaoProductXid, "zentaoProductXid");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupIntegrationsZentaoPayload[url=" + url + ", apiUrl=" + apiUrl
                + ", apiToken=<redacted>, zentaoProductXid=" + zentaoProductXid + ", useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
