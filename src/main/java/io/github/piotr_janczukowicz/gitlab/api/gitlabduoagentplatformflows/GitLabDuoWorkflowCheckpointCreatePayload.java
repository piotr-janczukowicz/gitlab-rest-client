package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoWorkflowCheckpointCreatePayload(
        String threadTs,
        @Nullable String parentTs,
        @Nullable String checkpointNs,

        @Nullable Map<String, Object> checkpoint,
        @Nullable String compressedCheckpoint,

        Map<String, Object> metadata,
        @Nullable String modelMetadataJson,
        @Nullable String flowMetadataJson,
        @Nullable Integer currentThread,
        @Nullable List<String> channelKeys,
        @Nullable List<String> consumedMessageIds,
        @Nullable List<GitLabDuoWorkflowCheckpointCreateChannelBlob> channelBlobs) {
    public GitLabDuoWorkflowCheckpointCreatePayload {
        requireNonNull(threadTs, "threadTs");
        requireMaxLength(checkpointNs, 4096, "checkpointNs");
        checkpoint = MapUtils.deepCopy(checkpoint);
        metadata = MapUtils.deepCopy(requireNonNull(metadata, "metadata"));
        channelKeys = ListUtils.copy(channelKeys);
        consumedMessageIds = ListUtils.copy(requireSizeAtMost(consumedMessageIds, 100, "consumedMessageIds"));
        channelBlobs = ListUtils.copy(channelBlobs);
    }
}
