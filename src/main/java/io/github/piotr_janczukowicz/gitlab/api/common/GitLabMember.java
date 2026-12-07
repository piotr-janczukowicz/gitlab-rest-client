package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMember(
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
        @Nullable GitLabAccessLevel accessLevel,

        @Nullable Instant createdAt,
        @Nullable GitLabUserBasic createdBy,

        @Nullable LocalDate expiresAt,
        @Nullable Boolean twoFactorEnabled,
        @Nullable GitLabIdentity groupSamlIdentity,
        @Nullable GitLabScimIdentity groupScimIdentity,
        @Nullable String email,
        @Nullable Boolean isUsingSeat,
        @Nullable Boolean override,
        @Nullable String membershipState,
        @Nullable GitLabMemberRole memberRole) {}
