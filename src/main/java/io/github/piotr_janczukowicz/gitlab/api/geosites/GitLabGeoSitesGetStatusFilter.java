package io.github.piotr_janczukowicz.gitlab.api.geosites;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoSitesGetStatusFilter(@Nullable Boolean refresh) {
    public static GitLabGeoSitesGetStatusFilter empty() {
        return GitLabGeoSitesGetStatusFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().value("refresh", refresh).build();
    }
}
