package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLinkedEpicsCreatePayload(
        String targetGroupId, long targetEpicIid, @Nullable GitLabGroupLinkedEpicsCreateLinkType linkType) {
    public GitLabGroupLinkedEpicsCreatePayload {
        requireNonNull(targetGroupId, "targetGroupId");
    }
}
