package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PersonalAccessTokensCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupAssociationDetailsIsCopied() {
        final GitLabGroupAssociationDetails fixture = PersonalAccessTokensCatalogFixtures.groupAssociationDetails();

        assertThat(GitLabGroupAssociationDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenAssociationsIsCopied() {
        final GitLabPersonalAccessTokenAssociations fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokenAssociations();

        assertThat(GitLabPersonalAccessTokenAssociationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenCreateGranularScopeIsCopied() {
        final GitLabPersonalAccessTokenCreateGranularScope fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreateGranularScope();

        assertThat(GitLabPersonalAccessTokenCreateGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokenCreatePayloadIsCopied() {
        final GitLabPersonalAccessTokenCreatePayload fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokenCreatePayload();

        assertThat(GitLabPersonalAccessTokenCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokensGetSelfAssociationsFilterIsCopied() {
        final GitLabPersonalAccessTokensGetSelfAssociationsFilter fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokensGetSelfAssociationsFilter();

        assertThat(GitLabPersonalAccessTokensGetSelfAssociationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokensListFilterIsCopied() {
        final GitLabPersonalAccessTokensListFilter fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokensListFilter();

        assertThat(GitLabPersonalAccessTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokensRotatePayloadIsCopied() {
        final GitLabPersonalAccessTokensRotatePayload fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokensRotatePayload();

        assertThat(GitLabPersonalAccessTokensRotatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalAccessTokensRotateSelfPayloadIsCopied() {
        final GitLabPersonalAccessTokensRotateSelfPayload fixture =
                PersonalAccessTokensCatalogFixtures.personalAccessTokensRotateSelfPayload();

        assertThat(GitLabPersonalAccessTokensRotateSelfPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAssociationDetailsIsCopied() {
        final GitLabProjectAssociationDetails fixture = PersonalAccessTokensCatalogFixtures.projectAssociationDetails();

        assertThat(GitLabProjectAssociationDetailsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAssociationDetailsAccessLevelsIsCopied() {
        final GitLabProjectAssociationDetailsAccessLevels fixture =
                PersonalAccessTokensCatalogFixtures.projectAssociationDetailsAccessLevels();

        assertThat(GitLabProjectAssociationDetailsAccessLevelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
