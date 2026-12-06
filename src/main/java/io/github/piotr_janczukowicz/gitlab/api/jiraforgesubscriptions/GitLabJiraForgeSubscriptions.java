package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraForgeSubscriptions(@Nullable List<GitLabJiraConnectSubscriptionEntity> subscriptions) {}
