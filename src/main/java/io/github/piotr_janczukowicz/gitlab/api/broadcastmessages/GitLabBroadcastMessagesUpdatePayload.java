package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBroadcastMessagesUpdatePayload(
        @Nullable String message,
        @Nullable Instant startsAt,
        @Nullable Instant endsAt,
        @Deprecated @Nullable String color,
        @Deprecated @Nullable String font,
        @Nullable List<GitLabBroadcastMessagesUpdateTargetAccessLevel> targetAccessLevels,
        @Nullable String targetPath,
        @Nullable GitLabBroadcastMessagesUpdateBroadcastType broadcastType,
        @Nullable Boolean dismissable,
        @Nullable GitLabBroadcastMessagesUpdateTheme theme) {
    public GitLabBroadcastMessagesUpdatePayload {
        targetAccessLevels = ListUtils.copy(targetAccessLevels);
    }
}
