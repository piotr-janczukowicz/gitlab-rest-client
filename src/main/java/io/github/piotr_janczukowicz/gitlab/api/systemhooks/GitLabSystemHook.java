package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSystemHook(
        @Nullable Long id,
        @Nullable String url,
        @Nullable String name,
        @Nullable String description,
        @Nullable Instant createdAt,
        @Nullable Boolean pushEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean repositoryUpdateEvents,
        @Nullable Boolean enableSslVerification,
        @Nullable Long organizationId,
        @Nullable String alertStatus,
        @Nullable Instant disabledUntil,

        @Nullable List<Map<String, Object>> urlVariables,
        @Nullable String pushEventsBranchFilter,
        @Nullable String branchFilterStrategy,
        @Nullable String customWebhookTemplate,

        @Nullable List<Map<String, Object>> customHeaders,
        @Nullable Boolean tokenPresent,
        @Nullable Boolean signingTokenPresent,
        @Nullable Boolean logSuccessfulDeliveries,
        @Nullable Boolean logFailedDeliveries) {}
