package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraConnectSubscriptionEntity(
        @Nullable Instant createdAt,
        @Nullable String unlinkPath,
        @Nullable GitLabJiraConnectGroupEntity group) {}
