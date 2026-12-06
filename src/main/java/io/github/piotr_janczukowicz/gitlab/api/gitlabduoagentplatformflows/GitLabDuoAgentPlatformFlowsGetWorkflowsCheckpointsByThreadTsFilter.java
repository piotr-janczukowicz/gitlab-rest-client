package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter(
        String threadTs, @Nullable Boolean acceptCompressed) {
    public GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter {
        requireNotBlank(threadTs, "threadTs");
    }

    public static GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilter of(final String threadTs) {
        return GitLabDuoAgentPlatformFlowsGetWorkflowsCheckpointsByThreadTsFilterBuilder.builder()
                .threadTs(threadTs)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("thread_ts", threadTs)
                .value("accept_compressed", acceptCompressed)
                .build();
    }
}
