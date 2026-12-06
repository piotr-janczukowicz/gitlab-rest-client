package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ServiceAccountsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsCreatePayloadIsCopied() {
        final GitLabGroupServiceAccountsCreatePayload fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsCreatePayload();

        assertThat(GitLabGroupServiceAccountsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsCreatePersonalAccessTokenPayloadIsCopied() {
        final GitLabGroupServiceAccountsCreatePersonalAccessTokenPayload fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsCreatePersonalAccessTokenPayload();

        assertThat(GitLabGroupServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsDeleteFilterIsCopied() {
        final GitLabGroupServiceAccountsDeleteFilter fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsDeleteFilter();

        assertThat(GitLabGroupServiceAccountsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsListFilterIsCopied() {
        final GitLabGroupServiceAccountsListFilter fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsListFilter();

        assertThat(GitLabGroupServiceAccountsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsListPersonalAccessTokensFilterIsCopied() {
        final GitLabGroupServiceAccountsListPersonalAccessTokensFilter fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsListPersonalAccessTokensFilter();

        assertThat(GitLabGroupServiceAccountsListPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsRotatePersonalAccessTokenPayloadIsCopied() {
        final GitLabGroupServiceAccountsRotatePersonalAccessTokenPayload fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsRotatePersonalAccessTokenPayload();

        assertThat(GitLabGroupServiceAccountsRotatePersonalAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupServiceAccountsUpdatePayloadIsCopied() {
        final GitLabGroupServiceAccountsUpdatePayload fixture =
                ServiceAccountsCatalogFixtures.groupServiceAccountsUpdatePayload();

        assertThat(GitLabGroupServiceAccountsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceServiceAccountsCreatePayloadIsCopied() {
        final GitLabInstanceServiceAccountsCreatePayload fixture =
                ServiceAccountsCatalogFixtures.instanceServiceAccountsCreatePayload();

        assertThat(GitLabInstanceServiceAccountsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceServiceAccountsListFilterIsCopied() {
        final GitLabInstanceServiceAccountsListFilter fixture =
                ServiceAccountsCatalogFixtures.instanceServiceAccountsListFilter();

        assertThat(GitLabInstanceServiceAccountsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceServiceAccountsUpdatePayloadIsCopied() {
        final GitLabInstanceServiceAccountsUpdatePayload fixture =
                ServiceAccountsCatalogFixtures.instanceServiceAccountsUpdatePayload();

        assertThat(GitLabInstanceServiceAccountsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsCreatePayloadIsCopied() {
        final GitLabProjectServiceAccountsCreatePayload fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePayload();

        assertThat(GitLabProjectServiceAccountsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsCreatePersonalAccessTokenPayloadIsCopied() {
        final GitLabProjectServiceAccountsCreatePersonalAccessTokenPayload fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsCreatePersonalAccessTokenPayload();

        assertThat(GitLabProjectServiceAccountsCreatePersonalAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsDeleteFilterIsCopied() {
        final GitLabProjectServiceAccountsDeleteFilter fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsDeleteFilter();

        assertThat(GitLabProjectServiceAccountsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsListFilterIsCopied() {
        final GitLabProjectServiceAccountsListFilter fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsListFilter();

        assertThat(GitLabProjectServiceAccountsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsListPersonalAccessTokensFilterIsCopied() {
        final GitLabProjectServiceAccountsListPersonalAccessTokensFilter fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsListPersonalAccessTokensFilter();

        assertThat(GitLabProjectServiceAccountsListPersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsRotatePersonalAccessTokenPayloadIsCopied() {
        final GitLabProjectServiceAccountsRotatePersonalAccessTokenPayload fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsRotatePersonalAccessTokenPayload();

        assertThat(GitLabProjectServiceAccountsRotatePersonalAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectServiceAccountsUpdatePayloadIsCopied() {
        final GitLabProjectServiceAccountsUpdatePayload fixture =
                ServiceAccountsCatalogFixtures.projectServiceAccountsUpdatePayload();

        assertThat(GitLabProjectServiceAccountsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServiceAccountIsCopied() {
        final GitLabServiceAccount fixture = ServiceAccountsCatalogFixtures.serviceAccount();

        assertThat(GitLabServiceAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
