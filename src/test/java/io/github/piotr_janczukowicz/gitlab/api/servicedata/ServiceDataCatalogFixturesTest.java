package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ServiceDataCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenServiceDataCreateIncrementUniqueUserPayloadIsCopied() {
        final GitLabServiceDataCreateIncrementUniqueUserPayload fixture =
                ServiceDataCatalogFixtures.serviceDataCreateIncrementUniqueUserPayload();

        assertThat(GitLabServiceDataCreateIncrementUniqueUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServiceDataCreateTrackEventPayloadIsCopied() {
        final GitLabServiceDataCreateTrackEventPayload fixture =
                ServiceDataCatalogFixtures.serviceDataCreateTrackEventPayload();

        assertThat(GitLabServiceDataCreateTrackEventPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServiceDataGetMetricDefinitionsFilterIsCopied() {
        final GitLabServiceDataGetMetricDefinitionsFilter fixture =
                ServiceDataCatalogFixtures.serviceDataGetMetricDefinitionsFilter();

        assertThat(GitLabServiceDataGetMetricDefinitionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServiceDataIncrementCounterPayloadIsCopied() {
        final GitLabServiceDataIncrementCounterPayload fixture =
                ServiceDataCatalogFixtures.serviceDataIncrementCounterPayload();

        assertThat(GitLabServiceDataIncrementCounterPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenServiceDataTrackEventPayloadIsCopied() {
        final GitLabServiceDataTrackEventPayload fixture = ServiceDataCatalogFixtures.serviceDataTrackEventPayload();

        assertThat(GitLabServiceDataTrackEventPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
