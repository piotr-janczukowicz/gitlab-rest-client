package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssuableReferences;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRelatedEpic(
        @Nullable Long id,
        @Nullable Long workItemId,
        @Nullable Long iid,
        @Nullable String color,
        @Nullable String textColor,
        @Nullable Long groupId,
        @Nullable Long parentId,
        @Nullable Long parentIid,
        @Nullable Boolean imported,
        @Nullable String importedFrom,
        @Nullable String title,
        @Nullable String description,
        @Nullable Boolean confidential,
        @Nullable GitLabUserBasic author,
        @Nullable LocalDate startDate,
        @Nullable Boolean startDateIsFixed,
        @Nullable LocalDate startDateFixed,
        @Nullable Instant startDateFromInheritedSource,
        @Nullable Instant startDateFromMilestones,
        @Nullable LocalDate endDate,
        @Nullable LocalDate dueDate,
        @Nullable Boolean dueDateIsFixed,
        @Nullable LocalDate dueDateFixed,
        @Nullable Instant dueDateFromInheritedSource,
        @Nullable Instant dueDateFromMilestones,
        @Nullable String state,
        @Nullable String webEditUrl,
        @Nullable String webUrl,
        @Nullable GitLabIssuableReferences references,
        @Nullable String reference,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant closedAt,
        @Nullable List<String> labels,
        @Nullable Integer upvotes,
        @Nullable Integer downvotes,
        @Nullable Boolean subscribed,
        @JsonProperty("_links") @Nullable GitLabRelatedEpicLinks links,
        @Nullable Long relatedEpicLinkId,
        @Nullable String linkType,
        @Nullable Instant linkCreatedAt,
        @Nullable Instant linkUpdatedAt) {}
