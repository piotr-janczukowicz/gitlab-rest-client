package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter(
        @Nullable Boolean acceptCompressed,
        @Nullable String checkpointNs,
        @Nullable List<String> channels) {
    public GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter {
        requireMaxLength(checkpointNs, 4096, "checkpointNs");
        channels = ListUtils.copy(requireSizeAtMost(channels, 100, "channels"));
    }

    public static GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilter empty() {
        return GitLabDuoAgentPlatformFlowsListWorkflowsCheckpointsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("accept_compressed", acceptCompressed)
                .text("checkpoint_ns", checkpointNs)
                .list("channels", channels)
                .build();
    }
}
