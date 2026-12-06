package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsGetTraceFilterTest {

    @Test
    void constructor_shouldRefuse_whenByteOffsetIsBelowTheMinimum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteOffset(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenByteOffsetIsTheMinimum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteOffset(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenByteLimitIsBelowTheMinimum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteLimit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenByteLimitIsTheMinimum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteLimit(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenByteLimitIsAboveTheMaximum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteLimit(512_001);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenByteLimitIsTheMaximum() {
        final GitLabProjectJobsGetTraceFilterBuilder builder = GitLabProjectJobsGetTraceFilterBuilder.builder(
                        GitLabProjectJobsGetTraceFilterBuilder.builder()
                                .byteOffset(1)
                                .byteLimit(1)
                                .build())
                .byteLimit(512_000);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectJobsGetTraceFilter filter = GitLabProjectJobsGetTraceFilterBuilder.builder()
                .byteOffset(1)
                .byteLimit(1)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("byte_offset", "1"), Map.entry("byte_limit", "1"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectJobsGetTraceFilter filter =
                GitLabProjectJobsGetTraceFilterBuilder.builder().byteOffset(1).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("byte_offset", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectJobsGetTraceFilter filter = GitLabProjectJobsGetTraceFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
