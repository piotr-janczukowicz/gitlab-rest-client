package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireWholeSeconds;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsCreateSlackEventPayload(
        @Nullable String token,
        @Nullable String teamId,
        @Nullable String apiAppId,

        @Nullable Map<String, Object> event,
        @Nullable String type,
        @Nullable String eventId,

        @EpochInstant(EpochUnit.SECONDS) @Nullable Instant eventTime,
        @Nullable List<String> authedUsers) {
    public GitLabProjectIntegrationsCreateSlackEventPayload {
        event = MapUtils.deepCopy(event);
        requireWholeSeconds(eventTime, "eventTime");
        authedUsers = ListUtils.copy(authedUsers);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsCreateSlackEventPayload[token=<redacted>, teamId=" + teamId + ", apiAppId="
                + apiAppId + ", event=" + event + ", type=" + type + ", eventId=" + eventId + ", eventTime=" + eventTime
                + ", authedUsers=" + authedUsers + "]";
    }
}
