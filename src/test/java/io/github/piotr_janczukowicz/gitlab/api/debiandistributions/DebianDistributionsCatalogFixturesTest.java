package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DebianDistributionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectDebianDistributionsCreatePayloadIsCopied() {
        final GitLabProjectDebianDistributionsCreatePayload fixture =
                DebianDistributionsCatalogFixtures.projectDebianDistributionsCreatePayload();

        assertThat(GitLabProjectDebianDistributionsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDebianDistributionsDeleteFilterIsCopied() {
        final GitLabProjectDebianDistributionsDeleteFilter fixture =
                DebianDistributionsCatalogFixtures.projectDebianDistributionsDeleteFilter();

        assertThat(GitLabProjectDebianDistributionsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDebianDistributionsListFilterIsCopied() {
        final GitLabProjectDebianDistributionsListFilter fixture =
                DebianDistributionsCatalogFixtures.projectDebianDistributionsListFilter();

        assertThat(GitLabProjectDebianDistributionsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDebianDistributionsUpdatePayloadIsCopied() {
        final GitLabProjectDebianDistributionsUpdatePayload fixture =
                DebianDistributionsCatalogFixtures.projectDebianDistributionsUpdatePayload();

        assertThat(GitLabProjectDebianDistributionsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
