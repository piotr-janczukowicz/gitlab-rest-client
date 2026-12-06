package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespace(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String path,
        @Nullable String kind,
        @Nullable String fullPath,
        @Nullable Long parentId,
        @Nullable String avatarUrl,
        @Nullable String webUrl,
        @Nullable Integer membersCountWithDescendants,
        @Nullable Long rootRepositorySize,
        @Nullable Integer projectsCount,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable GitLabCiMinutesUsage ciMinutesUsage,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable Long additionalPurchasedStorageSize,
        @Nullable LocalDate additionalPurchasedStorageEndsOn,
        @Nullable Integer billableMembersCount,
        @Nullable Integer seatsInUse,
        @Nullable Integer maxSeatsUsed,
        @Nullable Instant maxSeatsUsedChangedAt,
        @Nullable LocalDate endDate,
        @Nullable String plan,
        @Nullable LocalDate trialEndsOn,
        @Nullable Boolean trial) {}
