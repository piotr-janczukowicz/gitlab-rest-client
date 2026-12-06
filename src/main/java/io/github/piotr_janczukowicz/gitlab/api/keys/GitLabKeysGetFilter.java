package io.github.piotr_janczukowicz.gitlab.api.keys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabKeysGetFilter(String fingerprint) {
    public GitLabKeysGetFilter {
        requireNotBlank(fingerprint, "fingerprint");
    }

    public static GitLabKeysGetFilter of(final String fingerprint) {
        return GitLabKeysGetFilterBuilder.builder().fingerprint(fingerprint).build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("fingerprint", fingerprint).build();
    }
}
