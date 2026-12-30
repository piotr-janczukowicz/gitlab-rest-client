package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UsersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenImpersonationTokenIsCopied() {
        final GitLabImpersonationToken fixture = UsersCatalogFixtures.impersonationToken();

        assertThat(GitLabImpersonationTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImpersonationTokenWithTokenIsCopied() {
        final GitLabImpersonationTokenWithToken fixture = UsersCatalogFixtures.impersonationTokenWithToken();

        assertThat(GitLabImpersonationTokenWithTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMembershipIsCopied() {
        final GitLabMembership fixture = UsersCatalogFixtures.membership();

        assertThat(GitLabMembershipBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserActivityIsCopied() {
        final GitLabUserActivity fixture = UsersCatalogFixtures.userActivity();

        assertThat(GitLabUserActivityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserAssociationsCountIsCopied() {
        final GitLabUserAssociationsCount fixture = UsersCatalogFixtures.userAssociationsCount();

        assertThat(GitLabUserAssociationsCountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCountsIsCopied() {
        final GitLabUserCounts fixture = UsersCatalogFixtures.userCounts();

        assertThat(GitLabUserCountsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserCreditCardValidationsIsCopied() {
        final GitLabUserCreditCardValidations fixture = UsersCatalogFixtures.userCreditCardValidations();

        assertThat(GitLabUserCreditCardValidationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPreferencesIsCopied() {
        final GitLabUserPreferences fixture = UsersCatalogFixtures.userPreferences();

        assertThat(GitLabUserPreferencesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserProfileIsCopied() {
        final GitLabUserProfile fixture = UsersCatalogFixtures.userProfile();

        assertThat(GitLabUserProfileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserStatusIsCopied() {
        final GitLabUserStatus fixture = UsersCatalogFixtures.userStatus();

        assertThat(GitLabUserStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserSupportPinIsCopied() {
        final GitLabUserSupportPin fixture = UsersCatalogFixtures.userSupportPin();

        assertThat(GitLabUserSupportPinBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserWithAdminIsCopied() {
        final GitLabUserWithAdmin fixture = UsersCatalogFixtures.userWithAdmin();

        assertThat(GitLabUserWithAdminBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreateEmailPayloadIsCopied() {
        final GitLabUsersCreateEmailPayload fixture = UsersCatalogFixtures.usersCreateEmailPayload();

        assertThat(GitLabUsersCreateEmailPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreateImpersonationTokenGranularScopeIsCopied() {
        final GitLabUsersCreateImpersonationTokenGranularScope fixture =
                UsersCatalogFixtures.usersCreateImpersonationTokenGranularScope();

        assertThat(GitLabUsersCreateImpersonationTokenGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreateImpersonationTokenPayloadIsCopied() {
        final GitLabUsersCreateImpersonationTokenPayload fixture =
                UsersCatalogFixtures.usersCreateImpersonationTokenPayload();

        assertThat(GitLabUsersCreateImpersonationTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreatePayloadIsCopied() {
        final GitLabUsersCreatePayload fixture = UsersCatalogFixtures.usersCreatePayload();

        assertThat(GitLabUsersCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreateRunnerPayloadIsCopied() {
        final GitLabUsersCreateRunnerPayload fixture = UsersCatalogFixtures.usersCreateRunnerPayload();

        assertThat(GitLabUsersCreateRunnerPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersCreditCardValidationPayloadIsCopied() {
        final GitLabUsersCreditCardValidationPayload fixture = UsersCatalogFixtures.usersCreditCardValidationPayload();

        assertThat(GitLabUsersCreditCardValidationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersDeleteFilterIsCopied() {
        final GitLabUsersDeleteFilter fixture = UsersCatalogFixtures.usersDeleteFilter();

        assertThat(GitLabUsersDeleteFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersGetFilterIsCopied() {
        final GitLabUsersGetFilter fixture = UsersCatalogFixtures.usersGetFilter();

        assertThat(GitLabUsersGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersListActivitiesFilterIsCopied() {
        final GitLabUsersListActivitiesFilter fixture = UsersCatalogFixtures.usersListActivitiesFilter();

        assertThat(GitLabUsersListActivitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersListFilterIsCopied() {
        final GitLabUsersListFilter fixture = UsersCatalogFixtures.usersListFilter();

        assertThat(GitLabUsersListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersListImpersonationTokensFilterIsCopied() {
        final GitLabUsersListImpersonationTokensFilter fixture =
                UsersCatalogFixtures.usersListImpersonationTokensFilter();

        assertThat(GitLabUsersListImpersonationTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersListMembershipsFilterIsCopied() {
        final GitLabUsersListMembershipsFilter fixture = UsersCatalogFixtures.usersListMembershipsFilter();

        assertThat(GitLabUsersListMembershipsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersPatchStatusPayloadIsCopied() {
        final GitLabUsersPatchStatusPayload fixture = UsersCatalogFixtures.usersPatchStatusPayload();

        assertThat(GitLabUsersPatchStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersUpdatePayloadIsCopied() {
        final GitLabUsersUpdatePayload fixture = UsersCatalogFixtures.usersUpdatePayload();

        assertThat(GitLabUsersUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersUpdatePreferencePayloadIsCopied() {
        final GitLabUsersUpdatePreferencePayload fixture = UsersCatalogFixtures.usersUpdatePreferencePayload();

        assertThat(GitLabUsersUpdatePreferencePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUsersUpdateStatusPayloadIsCopied() {
        final GitLabUsersUpdateStatusPayload fixture = UsersCatalogFixtures.usersUpdateStatusPayload();

        assertThat(GitLabUsersUpdateStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
