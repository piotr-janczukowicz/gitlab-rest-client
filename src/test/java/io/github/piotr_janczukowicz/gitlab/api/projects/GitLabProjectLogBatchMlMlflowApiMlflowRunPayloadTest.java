package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunIdIsNull() {
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload())
                        .runId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runId");
    }

    @Test
    void constructor_shouldCopyMetrics_whenSourceChanges() {
        final List<GitLabProjectLogBatchMlMlflowApiMlflowRunMetric> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric()));
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload value =
                GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload())
                        .metrics(source)
                        .build();

        source.clear();

        assertThat(value.metrics())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunMetric()));
    }

    @Test
    void constructor_shouldCopyParams_whenSourceChanges() {
        final List<GitLabProjectLogBatchMlMlflowApiMlflowRunParam> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunParam()));
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload value =
                GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload())
                        .params(source)
                        .build();

        source.clear();

        assertThat(value.params())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunParam()));
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final List<GitLabProjectLogBatchMlMlflowApiMlflowRunTag> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunTag()));
        final GitLabProjectLogBatchMlMlflowApiMlflowRunPayload value =
                GitLabProjectLogBatchMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags()).isEqualTo(List.of(ProjectsCatalogFixtures.projectLogBatchMlMlflowApiMlflowRunTag()));
    }
}
