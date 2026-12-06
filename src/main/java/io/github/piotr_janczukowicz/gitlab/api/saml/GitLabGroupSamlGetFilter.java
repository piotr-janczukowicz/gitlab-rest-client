package io.github.piotr_janczukowicz.gitlab.api.saml;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupSamlGetFilter(@Nullable String provider) {
    public static GitLabGroupSamlGetFilter empty() {
        return GitLabGroupSamlGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("provider", provider).build();
    }
}
