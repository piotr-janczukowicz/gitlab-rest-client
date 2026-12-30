package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserProfile(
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
        @Nullable String bioHtml,
        @Nullable String localTimeIso8601) {}
