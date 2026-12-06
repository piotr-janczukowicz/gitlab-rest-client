package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWebhooksListEventsFilter(
        @Nullable List<GitLabProjectWebhooksListEventsStatus> status) {
    public GitLabProjectWebhooksListEventsFilter {
        status = ListUtils.copy(status);
    }

    public static GitLabProjectWebhooksListEventsFilter empty() {
        return GitLabProjectWebhooksListEventsFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .list("status", status, GitLabProjectWebhooksListEventsStatus::value)
                .build();
    }
}
