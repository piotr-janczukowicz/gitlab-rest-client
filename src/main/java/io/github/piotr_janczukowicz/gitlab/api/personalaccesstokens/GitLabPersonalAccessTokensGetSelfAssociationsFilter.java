package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPersonalAccessTokensGetSelfAssociationsFilter(
        @Nullable GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel minAccessLevel) {
    public static GitLabPersonalAccessTokensGetSelfAssociationsFilter empty() {
        return GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value(
                        "min_access_level",
                        minAccessLevel,
                        GitLabPersonalAccessTokensGetSelfAssociationsMinAccessLevel::value)
                .build();
    }
}
