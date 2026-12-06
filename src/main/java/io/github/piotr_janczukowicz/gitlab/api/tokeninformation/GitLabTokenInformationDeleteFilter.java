package io.github.piotr_janczukowicz.gitlab.api.tokeninformation;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTokenInformationDeleteFilter(String token) {
    public GitLabTokenInformationDeleteFilter {
        requireNotBlank(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabTokenInformationDeleteFilter[token=<redacted>]";
    }

    public static GitLabTokenInformationDeleteFilter of(final String token) {
        return GitLabTokenInformationDeleteFilterBuilder.builder().token(token).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("token", token).build();
    }
}
