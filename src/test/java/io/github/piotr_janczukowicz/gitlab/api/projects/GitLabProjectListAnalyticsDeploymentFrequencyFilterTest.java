package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectListAnalyticsDeploymentFrequencyFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIsNull() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder builder =
                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder(
                                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                                        .environment("environment")
                                        .from(Instant.parse("2026-01-01T00:00:00Z"))
                                        .to(Instant.parse("2026-01-01T00:00:00Z"))
                                        .interval(GitLabProjectListAnalyticsDeploymentFrequencyInterval.ALL)
                                        .build())
                        .environment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environment");
    }

    @Test
    void constructor_shouldRefuseBlank_whenEnvironmentIsBlank() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder builder =
                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder(
                                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                                        .environment("environment")
                                        .from(Instant.parse("2026-01-01T00:00:00Z"))
                                        .to(Instant.parse("2026-01-01T00:00:00Z"))
                                        .interval(GitLabProjectListAnalyticsDeploymentFrequencyInterval.ALL)
                                        .build())
                        .environment(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("environment");
    }

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder builder =
                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder(
                                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                                        .environment("environment")
                                        .from(Instant.parse("2026-01-01T00:00:00Z"))
                                        .to(Instant.parse("2026-01-01T00:00:00Z"))
                                        .interval(GitLabProjectListAnalyticsDeploymentFrequencyInterval.ALL)
                                        .build())
                        .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilter filter =
                GitLabProjectListAnalyticsDeploymentFrequencyFilterBuilder.builder()
                        .environment("environment")
                        .from(Instant.parse("2026-01-01T00:00:00Z"))
                        .to(Instant.parse("2026-01-01T00:00:00Z"))
                        .interval(GitLabProjectListAnalyticsDeploymentFrequencyInterval.ALL)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("environment", "environment"),
                        Map.entry("from", "2026-01-01T00:00:00Z"),
                        Map.entry("to", "2026-01-01T00:00:00Z"),
                        Map.entry("interval", "all"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectListAnalyticsDeploymentFrequencyFilter filter =
                GitLabProjectListAnalyticsDeploymentFrequencyFilter.of(
                        "environment", Instant.parse("2026-01-01T00:00:00Z"));

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("environment", "environment"), Map.entry("from", "2026-01-01T00:00:00Z"));
    }
}
