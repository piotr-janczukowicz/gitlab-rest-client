package io.github.piotr_janczukowicz.gitlab.api.vulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesAiDetectionFlagPayloadTest {

    @Test
    void constructor_shouldRefuse_whenConfidenceScoreIsBelowTheMinimum() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .confidenceScore(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenConfidenceScoreIsTheMinimum() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .confidenceScore(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenConfidenceScoreIsAboveTheMaximum() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .confidenceScore(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenConfidenceScoreIsTheMaximum() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .confidenceScore(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooShort() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .description("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMinimumLength() {
        final GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder builder =
                GitLabVulnerabilitiesAiDetectionFlagPayloadBuilder.builder(
                                VulnerabilitiesCatalogFixtures.vulnerabilitiesAiDetectionFlagPayload())
                        .description("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
