package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRolloutsCreatePayload(
        @Nullable String topic,
        @Nullable String type,
        @Nullable GitLabRolloutsCreateData data,

        @Nullable Map<String, Object> value,
        @Nullable List<GitLabRolloutsCreateChannelToken> channelTokens) {
    public GitLabRolloutsCreatePayload {
        requireMaxLength(type, 255, "type");
        value = MapUtils.deepCopy(value);
        channelTokens = ListUtils.copy(channelTokens);
        if ((data == null && value == null) || (data != null && value != null)) {
            throw new IllegalArgumentException("exactly one of data or value is required");
        }
    }
}
