package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectLogBatchMlMlflowApiMlflowRunMetricTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder =
                GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenTimestampIsNull() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder =
                GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric())
                        .timestamp(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("timestamp");
    }

    @Test
    void constructor_shouldRefuse_whenTimestampIsFinerThanItsUnit() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder =
                GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric())
                        .timestamp(Instant.ofEpochMilli(0).plusNanos(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTimestampIsAWholeNumberOfItsUnit() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder builder =
                GitLabProjectLogBatchMlMlflowApiMlflowRunMetricBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric())
                        .timestamp(Instant.ofEpochMilli(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
