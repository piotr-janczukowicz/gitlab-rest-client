package io.github.piotr_janczukowicz.gitlab.api.jiraforgesubscriptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabJiraConnectGroupEntity(
        @Nullable String name,
        @Nullable String avatarUrl,
        @Nullable String fullName,
        @Nullable String description) {}
