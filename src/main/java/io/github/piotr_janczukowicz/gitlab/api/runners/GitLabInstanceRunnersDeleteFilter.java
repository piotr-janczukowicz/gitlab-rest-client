package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersDeleteFilter(String token) {
    public GitLabInstanceRunnersDeleteFilter {
        requireNotBlank(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceRunnersDeleteFilter[token=<redacted>]";
    }

    public static GitLabInstanceRunnersDeleteFilter of(final String token) {
        return GitLabInstanceRunnersDeleteFilterBuilder.builder().token(token).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("token", token).build();
    }
}
