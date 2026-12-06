package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AdvancedSearchRolloutCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAdvancedSearchRolloutUpdateRollbackPayloadIsCopied() {
        final GitLabAdvancedSearchRolloutUpdateRollbackPayload fixture =
                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRollbackPayload();

        assertThat(GitLabAdvancedSearchRolloutUpdateRollbackPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAdvancedSearchRolloutUpdateRolloutPayloadIsCopied() {
        final GitLabAdvancedSearchRolloutUpdateRolloutPayload fixture =
                AdvancedSearchRolloutCatalogFixtures.advancedSearchRolloutUpdateRolloutPayload();

        assertThat(GitLabAdvancedSearchRolloutUpdateRolloutPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
