package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersDeleteManagerFilter(String token, String systemId) {
    public GitLabInstanceRunnersDeleteManagerFilter {
        requireNotBlank(token, "token");
        requireNotBlank(systemId, "systemId");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceRunnersDeleteManagerFilter[token=<redacted>, systemId=" + systemId + "]";
    }

    public static GitLabInstanceRunnersDeleteManagerFilter of(final String token, final String systemId) {
        return GitLabInstanceRunnersDeleteManagerFilterBuilder.builder()
                .token(token)
                .systemId(systemId)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("token", token)
                .text("system_id", systemId)
                .build();
    }
}
