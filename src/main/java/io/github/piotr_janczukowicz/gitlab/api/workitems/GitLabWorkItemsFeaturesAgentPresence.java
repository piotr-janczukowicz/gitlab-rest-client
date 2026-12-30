package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesAgentPresence(
        @Nullable String sessionId,
        @Nullable String sessionWebPath,
        @Nullable String agentName,
        @Nullable String agentCatalogWebPath,
        @Nullable String sourceType,
        @Nullable String sourceLink,
        @Nullable GitLabWorkItemsFeaturesAgentPresenceTriggerSource triggerSource,
        @Nullable GitLabUserBasic user,
        @Nullable GitLabWorkItemsFeaturesAgentPresenceUserPermissions userPermissions) {}
