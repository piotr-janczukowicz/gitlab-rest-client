package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
public record GitLabMilestone(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Long projectId,
        @Nullable Long groupId,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabMilestoneState state,

        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable LocalDate dueDate,
        @Nullable LocalDate startDate,
        @Nullable Boolean expired,
        @Nullable String webUrl)
        implements GitLabProjectSearchListItem {}
