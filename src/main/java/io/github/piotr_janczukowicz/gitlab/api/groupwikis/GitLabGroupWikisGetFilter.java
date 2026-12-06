package io.github.piotr_janczukowicz.gitlab.api.groupwikis;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWikisGetFilter(
        @Nullable String version, @Nullable Boolean renderHtml) {
    public static GitLabGroupWikisGetFilter empty() {
        return GitLabGroupWikisGetFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("version", version)
                .value("render_html", renderHtml)
                .build();
    }
}
