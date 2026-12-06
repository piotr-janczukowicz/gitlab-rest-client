package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRolloutsCreateData(
        @Nullable List<Integer> position,
        @Nullable String stageName,
        @Nullable String environment,
        @Nullable String stepType,
        @Nullable String service,
        @Nullable String error,
        @Nullable String reason,
        @Nullable String reply) {
    public GitLabRolloutsCreateData {
        position = ListUtils.copy(position);
        requireMaxLength(stageName, 255, "stageName");
        requireMaxLength(environment, 255, "environment");
        requireMaxLength(stepType, 255, "stepType");
        requireMaxLength(service, 255, "service");
        requireMaxLength(error, 2000, "error");
        requireMaxLength(reason, 2000, "reason");
        requireMaxLength(reply, 255, "reply");
    }
}
