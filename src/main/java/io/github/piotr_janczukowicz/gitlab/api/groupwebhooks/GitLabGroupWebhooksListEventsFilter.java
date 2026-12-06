package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWebhooksListEventsFilter(@Nullable List<GitLabGroupWebhooksListEventsStatus> status) {
    public GitLabGroupWebhooksListEventsFilter {
        status = ListUtils.copy(status);
    }

    public static GitLabGroupWebhooksListEventsFilter empty() {
        return GitLabGroupWebhooksListEventsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("status", status, GitLabGroupWebhooksListEventsStatus::value)
                .build();
    }
}
