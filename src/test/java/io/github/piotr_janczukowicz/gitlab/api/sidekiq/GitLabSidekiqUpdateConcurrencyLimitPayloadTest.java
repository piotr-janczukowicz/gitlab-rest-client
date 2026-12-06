package io.github.piotr_janczukowicz.gitlab.api.sidekiq;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSidekiqUpdateConcurrencyLimitPayloadTest {

    @Test
    void constructor_shouldRefuse_whenTtlIsBelowTheMinimum() {
        final GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder =
                GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder.builder(
                                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload())
                        .ttl(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTtlIsTheMinimum() {
        final GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder =
                GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder.builder(
                                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload())
                        .ttl(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTtlIsAboveTheMaximum() {
        final GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder =
                GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder.builder(
                                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload())
                        .ttl(86_401);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTtlIsTheMaximum() {
        final GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder builder =
                GitLabSidekiqUpdateConcurrencyLimitPayloadBuilder.builder(
                                SidekiqCatalogFixtures.sidekiqUpdateConcurrencyLimitPayload())
                        .ttl(86_400);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
