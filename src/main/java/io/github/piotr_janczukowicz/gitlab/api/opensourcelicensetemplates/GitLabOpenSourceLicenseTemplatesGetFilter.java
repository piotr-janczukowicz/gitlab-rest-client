package io.github.piotr_janczukowicz.gitlab.api.opensourcelicensetemplates;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOpenSourceLicenseTemplatesGetFilter(
        @Nullable String project, @Nullable String fullname) {
    public static GitLabOpenSourceLicenseTemplatesGetFilter empty() {
        return GitLabOpenSourceLicenseTemplatesGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("project", project)
                .text("fullname", fullname)
                .build();
    }
}
