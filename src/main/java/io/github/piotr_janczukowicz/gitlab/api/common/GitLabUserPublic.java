package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserPublic(
        @Nullable Long id,
        @Nullable String username,
        @Nullable String publicEmail,
        @Nullable String name,
        @Nullable String state,
        @Nullable Boolean locked,
        @Nullable String avatarUrl,
        @Nullable String avatarPath,
        @Nullable List<GitLabCustomAttribute> customAttributes,
        @Nullable String webUrl,
        @Nullable Instant createdAt,
        @Nullable String bio,
        @Nullable String location,
        @Nullable String linkedin,
        @Nullable String twitter,
        @Nullable String discord,
        @Nullable String websiteUrl,
        @Nullable String github,
        @Nullable String jobTitle,
        @Nullable String pronouns,
        @Nullable String organization,
        @Nullable Boolean bot,
        @Nullable String workInformation,
        @Nullable Integer followers,
        @Nullable Integer following,
        @Nullable Boolean isFollowed,
        @Nullable String localTime,
        @Nullable Instant lastSignInAt,
        @Nullable Instant confirmedAt,
        @Nullable LocalDate lastActivityOn,
        @Nullable String email,
        @Nullable Long themeId,
        @Nullable Long colorSchemeId,
        @Nullable Integer projectsLimit,
        @Nullable Instant currentSignInAt,
        @Nullable List<GitLabIdentity> identities,
        @Nullable Boolean canCreateGroup,
        @Nullable Boolean canCreateProject,
        @Nullable Boolean twoFactorEnabled,
        @Nullable Boolean external,
        @Nullable Boolean privateProfile,
        @Nullable String commitEmail,
        @Nullable String preferredLanguage,
        @Nullable Integer sharedRunnersMinutesLimit,
        @Nullable Integer extraSharedRunnersMinutesLimit,
        @Nullable List<GitLabScimIdentity> scimIdentities) {}
