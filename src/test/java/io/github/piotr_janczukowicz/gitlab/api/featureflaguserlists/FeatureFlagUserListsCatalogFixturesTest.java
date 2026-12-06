package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class FeatureFlagUserListsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagUserListIsCopied() {
        final GitLabFeatureFlagUserList fixture = FeatureFlagUserListsCatalogFixtures.featureFlagUserList();

        assertThat(GitLabFeatureFlagUserListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagUserListsCreatePayloadIsCopied() {
        final GitLabProjectFeatureFlagUserListsCreatePayload fixture =
                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsCreatePayload();

        assertThat(GitLabProjectFeatureFlagUserListsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagUserListsListFilterIsCopied() {
        final GitLabProjectFeatureFlagUserListsListFilter fixture =
                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsListFilter();

        assertThat(GitLabProjectFeatureFlagUserListsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagUserListsUpdatePayloadIsCopied() {
        final GitLabProjectFeatureFlagUserListsUpdatePayload fixture =
                FeatureFlagUserListsCatalogFixtures.projectFeatureFlagUserListsUpdatePayload();

        assertThat(GitLabProjectFeatureFlagUserListsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
