package io.github.piotr_janczukowicz.gitlab.api.environments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectEnvironmentsDeleteReviewAppFilterTest {

    @Test
    void constructor_shouldRefuse_whenLimitIsBelowTheMinimum() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder(
                                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                                        .limit(1)
                                        .dryRun(true)
                                        .build())
                        .limit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLimitIsTheMinimum() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder(
                                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                                        .limit(1)
                                        .dryRun(true)
                                        .build())
                        .limit(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLimitIsAboveTheMaximum() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder(
                                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                                        .limit(1)
                                        .dryRun(true)
                                        .build())
                        .limit(1001);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLimitIsTheMaximum() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder builder =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder(
                                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                                        .limit(1)
                                        .dryRun(true)
                                        .build())
                        .limit(1000);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilter filter =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                        .limit(1)
                        .dryRun(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("before", "2026-01-01T00:00:00Z"),
                        Map.entry("limit", "1"),
                        Map.entry("dry_run", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilter filter =
                GitLabProjectEnvironmentsDeleteReviewAppFilterBuilder.builder()
                        .before(Instant.parse("2026-01-01T00:00:00Z"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("before", "2026-01-01T00:00:00Z"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectEnvironmentsDeleteReviewAppFilter filter =
                GitLabProjectEnvironmentsDeleteReviewAppFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
