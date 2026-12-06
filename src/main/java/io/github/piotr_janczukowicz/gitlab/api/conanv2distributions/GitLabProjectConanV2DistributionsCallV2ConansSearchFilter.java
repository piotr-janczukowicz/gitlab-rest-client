package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectConanV2DistributionsCallV2ConansSearchFilter(
        String q, @Nullable Boolean ignorecase) {
    public GitLabProjectConanV2DistributionsCallV2ConansSearchFilter {
        requireNotBlank(q, "q");
    }

    public static GitLabProjectConanV2DistributionsCallV2ConansSearchFilter of(final String q) {
        return GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder()
                .q(q)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("q", q)
                .value("ignorecase", ignorecase)
                .build();
    }
}
