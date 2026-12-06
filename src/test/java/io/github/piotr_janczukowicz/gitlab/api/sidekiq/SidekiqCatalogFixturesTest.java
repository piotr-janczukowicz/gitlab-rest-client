package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SidekiqCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSidekiqConcurrencyLimitIsCopied() {
        final GitLabSidekiqConcurrencyLimit fixture = SidekiqCatalogFixtures.sidekiqConcurrencyLimit();

        assertThat(GitLabSidekiqConcurrencyLimitBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSidekiqUpdateConcurrencyLimitPayloadIsCopied() {
        final GitLabSidekiqUpdateConcurrencyLimitPayload fixture =
                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload();

        assertThat(GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
