package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AccessTokensCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessTokensCreatePayloadIsCopied() {
        final GitLabGroupAccessTokensCreatePayload fixture =
                AccessTokensCatalogFixtures.groupAccessTokensCreatePayload();

        assertThat(GitLabGroupAccessTokensCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessTokensListFilterIsCopied() {
        final GitLabGroupAccessTokensListFilter fixture = AccessTokensCatalogFixtures.groupAccessTokensListFilter();

        assertThat(GitLabGroupAccessTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessTokensRotatePayloadIsCopied() {
        final GitLabGroupAccessTokensRotatePayload fixture =
                AccessTokensCatalogFixtures.groupAccessTokensRotatePayload();

        assertThat(GitLabGroupAccessTokensRotatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAccessTokensRotateSelfPayloadIsCopied() {
        final GitLabGroupAccessTokensRotateSelfPayload fixture =
                AccessTokensCatalogFixtures.groupAccessTokensRotateSelfPayload();

        assertThat(GitLabGroupAccessTokensRotateSelfPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessTokensCreatePayloadIsCopied() {
        final GitLabProjectAccessTokensCreatePayload fixture =
                AccessTokensCatalogFixtures.projectAccessTokensCreatePayload();

        assertThat(GitLabProjectAccessTokensCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessTokensListFilterIsCopied() {
        final GitLabProjectAccessTokensListFilter fixture = AccessTokensCatalogFixtures.projectAccessTokensListFilter();

        assertThat(GitLabProjectAccessTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessTokensRotatePayloadIsCopied() {
        final GitLabProjectAccessTokensRotatePayload fixture =
                AccessTokensCatalogFixtures.projectAccessTokensRotatePayload();

        assertThat(GitLabProjectAccessTokensRotatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAccessTokensRotateSelfPayloadIsCopied() {
        final GitLabProjectAccessTokensRotateSelfPayload fixture =
                AccessTokensCatalogFixtures.projectAccessTokensRotateSelfPayload();

        assertThat(GitLabProjectAccessTokensRotateSelfPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResourceAccessTokenWithTokenIsCopied() {
        final GitLabResourceAccessTokenWithToken fixture = AccessTokensCatalogFixtures.resourceAccessTokenWithToken();

        assertThat(GitLabResourceAccessTokenWithTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
