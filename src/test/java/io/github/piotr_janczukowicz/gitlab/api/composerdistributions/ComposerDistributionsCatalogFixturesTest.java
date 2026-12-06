package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ComposerDistributionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectComposerDistributionsCallArchiveFilterIsCopied() {
        final GitLabProjectComposerDistributionsCallArchiveFilter fixture =
                ComposerDistributionsCatalogFixtures.projectComposerDistributionsCallArchiveFilter();

        assertThat(GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectComposerDistributionsCreatePayloadIsCopied() {
        final GitLabProjectComposerDistributionsCreatePayload fixture =
                ComposerDistributionsCatalogFixtures.projectComposerDistributionsCreatePayload();

        assertThat(GitLabProjectComposerDistributionsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
