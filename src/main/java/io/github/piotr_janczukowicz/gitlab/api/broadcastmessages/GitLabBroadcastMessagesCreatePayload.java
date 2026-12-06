package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabBroadcastMessagesCreatePayload(
        String message,
        @Nullable Instant startsAt,
        @Nullable Instant endsAt,
        @Deprecated @Nullable String color,
        @Deprecated @Nullable String font,
        @Nullable List<GitLabBroadcastMessagesCreateTargetAccessLevel> targetAccessLevels,
        @Nullable String targetPath,
        @Nullable GitLabBroadcastMessagesCreateBroadcastType broadcastType,
        @Nullable Boolean dismissable,
        @Nullable GitLabBroadcastMessagesCreateTheme theme) {
    public GitLabBroadcastMessagesCreatePayload {
        requireNonNull(message, "message");
        targetAccessLevels = ListUtils.copy(targetAccessLevels);
    }
}
