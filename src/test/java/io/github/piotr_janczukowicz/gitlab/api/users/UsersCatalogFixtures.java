package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class UsersCatalogFixtures {

    private UsersCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabImpersonationToken impersonationToken() {
        return GitLabImpersonationTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(CommonCatalogFixtures.granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .impersonation(true)
                .build();
    }

    public static GitLabImpersonationTokenWithToken impersonationTokenWithToken() {
        return GitLabImpersonationTokenWithTokenBuilder.builder()
                .id(3_000_000_000L)
                .name("John Doe")
                .revoked(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("Token to manage api")
                .scopes(List.of("api"))
                .userId(3_000_000_000L)
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedIps(List.of("127.0.0.1"))
                .granularScopes(List.of(CommonCatalogFixtures.granularScope()))
                .active(true)
                .granular(true)
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .impersonation(true)
                .token("glpat-<example-token>")
                .build();
    }

    public static GitLabMembership membership() {
        return GitLabMembershipBuilder.builder()
                .sourceId(3_000_000_000L)
                .sourceName("source_name")
                .sourceType("source_type")
                .accessLevel("access_level")
                .build();
    }

    public static GitLabUserActivity userActivity() {
        return GitLabUserActivityBuilder.builder()
                .username("johndoe")
                .lastActivityOn(LocalDate.parse("2026-01-01"))
                .lastActivityAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabUserAssociationsCount userAssociationsCount() {
        return GitLabUserAssociationsCountBuilder.builder()
                .groupsCount(1)
                .projectsCount(1)
                .issuesCount(1)
                .mergeRequestsCount(1)
                .build();
    }

    public static GitLabUserCounts userCounts() {
        return GitLabUserCountsBuilder.builder()
                .mergeRequests(1)
                .assignedIssues(1)
                .assignedMergeRequests(1)
                .reviewRequestedMergeRequests(1)
                .todos(1)
                .build();
    }

    public static GitLabUserCreditCardValidations userCreditCardValidations() {
        return GitLabUserCreditCardValidationsBuilder.builder()
                .userId(3_000_000_000L)
                .creditCardValidatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUserPreferences userPreferences() {
        return GitLabUserPreferencesBuilder.builder()
                .id(3_000_000_000L)
                .userId(3_000_000_000L)
                .viewDiffsFileByFile(true)
                .showWhitespaceInDiffs(true)
                .passUserIdentitiesToCiJwt(true)
                .policyAdvancedEditor(true)
                .emojiSkinTone(GitLabUserPreferencesEmojiSkinTone.DEFAULT)
                .mobilePushWorkingHoursEnabled(true)
                .mobilePushWorkingHoursStart(1)
                .mobilePushWorkingHoursEnd(1)
                .mobilePushWorkingDays(List.of("monday"))
                .mobilePushWorkingHoursTimeZone("Europe/Berlin")
                .build();
    }

    public static GitLabUserProfile userProfile() {
        return GitLabUserProfileBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .bio("bio")
                .location("location")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .organization("organization")
                .bot(true)
                .workInformation("work_information")
                .followers(1)
                .following(1)
                .isFollowed(true)
                .localTime("local_time")
                .bioHtml("My <em>bio</em>.")
                .localTimeIso8601("local_time_iso8601")
                .build();
    }

    public static GitLabUserStatus userStatus() {
        return GitLabUserStatusBuilder.builder()
                .emoji("coffee")
                .message("I crave coffee")
                .availability("busy")
                .messageHtml("<p dir=\"auto\">I crave coffee</p>")
                .clearStatusAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUserSupportPin userSupportPin() {
        return GitLabUserSupportPinBuilder.builder()
                .pin("pin")
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUserWithAdmin userWithAdmin() {
        return GitLabUserWithAdminBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .bio("bio")
                .location("location")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .organization("organization")
                .bot(true)
                .workInformation("work_information")
                .followers(1)
                .following(1)
                .isFollowed(true)
                .localTime("local_time")
                .lastSignInAt(Instant.parse("2026-01-01T00:00:00Z"))
                .confirmedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityOn(LocalDate.parse("2026-01-01"))
                .email("john@example.com")
                .themeId(3_000_000_000L)
                .colorSchemeId(3_000_000_000L)
                .projectsLimit(1)
                .currentSignInAt(Instant.parse("2026-01-01T00:00:00Z"))
                .identities(List.of(CommonCatalogFixtures.identity()))
                .canCreateGroup(true)
                .canCreateProject(true)
                .twoFactorEnabled(true)
                .external(true)
                .privateProfile(true)
                .commitEmail("commit_email")
                .preferredLanguage("en")
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .scimIdentities(List.of(CommonCatalogFixtures.scimIdentity()))
                .isAdmin(true)
                .note("note")
                .namespaceId(3_000_000_000L)
                .provisionedByProjectId(3_000_000_000L)
                .createdBy(CommonCatalogFixtures.userBasic())
                .usingLicenseSeat(true)
                .isAuditor(true)
                .provisionedByGroupId(3_000_000_000L)
                .enterpriseGroupId(3_000_000_000L)
                .enterpriseGroupAssociatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUsersCreateEmailPayload usersCreateEmailPayload() {
        return GitLabUsersCreateEmailPayloadBuilder.builder()
                .email("email")
                .skipConfirmation(true)
                .build();
    }

    public static GitLabUsersCreateImpersonationTokenGranularScope usersCreateImpersonationTokenGranularScope() {
        return GitLabUsersCreateImpersonationTokenGranularScopeBuilder.builder()
                .access(GitLabUsersCreateImpersonationTokenGranularScopeAccess.PERSONAL_PROJECTS)
                .permissions(List.of("permission"))
                .projectIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabUsersCreateImpersonationTokenPayload usersCreateImpersonationTokenPayload() {
        return GitLabUsersCreateImpersonationTokenPayloadBuilder.builder()
                .name("name")
                .description("description")
                .expiresAt(LocalDate.parse("2026-01-01"))
                .scopes(List.of("scope"))
                .build();
    }

    public static GitLabUsersCreatePayload usersCreatePayload() {
        return GitLabUsersCreatePayloadBuilder.builder()
                .email("email")
                .password("password")
                .skipConfirmation(true)
                .name("name")
                .username("username")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .organization("organization")
                .projectsLimit(1)
                .externUid("extern_uid")
                .provider("provider")
                .bio("bio")
                .location("location")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .publicEmail("public_email")
                .commitEmail("commit_email")
                .admin(true)
                .canCreateGroup(true)
                .external(true)
                .themeId(3_000_000_000L)
                .colorSchemeId(3_000_000_000L)
                .privateProfile(true)
                .note("note")
                .viewDiffsFileByFile(true)
                .policyAdvancedEditor(true)
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .groupIdForSaml(1)
                .auditor(true)
                .build();
    }

    public static GitLabUsersCreateRunnerPayload usersCreateRunnerPayload() {
        return GitLabUsersCreateRunnerPayloadBuilder.builder()
                .runnerType(GitLabRunnerType.INSTANCE_TYPE)
                .groupId(3_000_000_000L)
                .projectId(3_000_000_000L)
                .description("description")
                .maintenanceNote("maintenance_note")
                .paused(true)
                .locked(true)
                .accessLevel(GitLabUsersCreateRunnerAccessLevel.NOT_PROTECTED)
                .runUntagged(true)
                .tagList(List.of("tag_list"))
                .maximumTimeout(1)
                .tokenExpiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .tokenRotationDeadline(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUsersCreditCardValidationPayload usersCreditCardValidationPayload() {
        return GitLabUsersCreditCardValidationPayloadBuilder.builder()
                .creditCardValidatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creditCardExpirationMonth(1)
                .creditCardExpirationYear(1)
                .creditCardHolderName("credit_card_holder_name")
                .creditCardMaskNumber("credit_card_mask_number")
                .creditCardType("credit_card_type")
                .zuoraPaymentMethodXid("zuora_payment_method_xid")
                .stripeSetupIntentXid("stripe_setup_intent_xid")
                .stripePaymentMethodXid("stripe_payment_method_xid")
                .stripeCardFingerprint("stripe_card_fingerprint")
                .build();
    }

    public static GitLabUsersDeleteFilter usersDeleteFilter() {
        return GitLabUsersDeleteFilterBuilder.builder().hardDelete(true).build();
    }

    public static GitLabUsersGetFilter usersGetFilter() {
        return GitLabUsersGetFilterBuilder.builder()
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabUsersListActivitiesFilter usersListActivitiesFilter() {
        return GitLabUsersListActivitiesFilterBuilder.builder()
                .from(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabUsersListFilter usersListFilter() {
        return GitLabUsersListFilterBuilder.builder()
                .username("username")
                .externUid("extern_uid")
                .publicEmail("public_email")
                .provider("provider")
                .search("search")
                .active(true)
                .humans(true)
                .external(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .withoutProjects(true)
                .withoutProjectBots(true)
                .admins(true)
                .twoFactor("two_factor")
                .excludeActive(true)
                .excludeExternal(true)
                .excludeHumans(true)
                .excludeInternal(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .skipLdap(true)
                .auditors(true)
                .build();
    }

    public static GitLabUsersListImpersonationTokensFilter usersListImpersonationTokensFilter() {
        return GitLabUsersListImpersonationTokensFilterBuilder.builder()
                .revoked(true)
                .state(GitLabUsersListImpersonationTokensState.ALL)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(LocalDate.parse("2026-01-01"))
                .expiresAfter(LocalDate.parse("2026-01-01"))
                .search("search")
                .sort("sort")
                .build();
    }

    public static GitLabUsersListMembershipsFilter usersListMembershipsFilter() {
        return GitLabUsersListMembershipsFilterBuilder.builder()
                .type(GitLabUsersListMembershipsType.PROJECT)
                .build();
    }

    public static GitLabUsersPatchStatusPayload usersPatchStatusPayload() {
        return GitLabUsersPatchStatusPayloadBuilder.builder()
                .emoji("emoji")
                .message("message")
                .availability("availability")
                .clearStatusAfter(GitLabUsersPatchStatusClearStatusAfter.N_30_MINUTES)
                .build();
    }

    public static GitLabUsersUpdatePayload usersUpdatePayload() {
        return GitLabUsersUpdatePayloadBuilder.builder()
                .email("email")
                .password("password")
                .skipReconfirmation(true)
                .name("name")
                .username("username")
                .linkedin("linkedin")
                .twitter("twitter")
                .discord("discord")
                .websiteUrl("website_url")
                .github("github")
                .organization("organization")
                .projectsLimit(1)
                .externUid("extern_uid")
                .provider("provider")
                .bio("bio")
                .location("location")
                .jobTitle("job_title")
                .pronouns("pronouns")
                .publicEmail("public_email")
                .commitEmail("commit_email")
                .admin(true)
                .canCreateGroup(true)
                .external(true)
                .themeId(3_000_000_000L)
                .colorSchemeId(3_000_000_000L)
                .privateProfile(true)
                .note("note")
                .viewDiffsFileByFile(true)
                .policyAdvancedEditor(true)
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .groupIdForSaml(1)
                .auditor(true)
                .build();
    }

    public static GitLabUsersUpdatePreferencePayload usersUpdatePreferencePayload() {
        return GitLabUsersUpdatePreferencePayloadBuilder.builder()
                .viewDiffsFileByFile(true)
                .build();
    }

    public static GitLabUsersUpdateStatusPayload usersUpdateStatusPayload() {
        return GitLabUsersUpdateStatusPayloadBuilder.builder()
                .emoji("emoji")
                .message("message")
                .availability("availability")
                .clearStatusAfter(GitLabUsersUpdateStatusClearStatusAfter.N_30_MINUTES)
                .build();
    }
}
