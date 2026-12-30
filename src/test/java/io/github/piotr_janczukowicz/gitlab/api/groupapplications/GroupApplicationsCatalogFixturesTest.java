package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupApplicationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupApplicationsCreateGranularScopeIsCopied() {
        final GitLabGroupApplicationsCreateGranularScope fixture =
                GroupApplicationsCatalogFixtures.groupApplicationsCreateGranularScope();

        assertThat(GitLabGroupApplicationsCreateGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupApplicationsCreatePayloadIsCopied() {
        final GitLabGroupApplicationsCreatePayload fixture =
                GroupApplicationsCatalogFixtures.groupApplicationsCreatePayload();

        assertThat(GitLabGroupApplicationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupApplicationsUpdateGranularScopeIsCopied() {
        final GitLabGroupApplicationsUpdateGranularScope fixture =
                GroupApplicationsCatalogFixtures.groupApplicationsUpdateGranularScope();

        assertThat(GitLabGroupApplicationsUpdateGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupApplicationsUpdatePayloadIsCopied() {
        final GitLabGroupApplicationsUpdatePayload fixture =
                GroupApplicationsCatalogFixtures.groupApplicationsUpdatePayload();

        assertThat(GitLabGroupApplicationsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
