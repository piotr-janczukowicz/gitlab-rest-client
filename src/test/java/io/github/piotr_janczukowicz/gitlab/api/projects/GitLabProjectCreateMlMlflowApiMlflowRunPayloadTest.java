package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateMlMlflowApiMlflowRunPayloadTest {

    @Test
    void constructor_shouldRefuse_whenStartTimeIsFinerThanItsUnit() {
        final GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload())
                        .startTime(Instant.ofEpochMilli(0).plusNanos(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenStartTimeIsAWholeNumberOfItsUnit() {
        final GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload())
                        .startTime(Instant.ofEpochMilli(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final List<GitLabProjectCreateMlMlflowApiMlflowRunTag> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunTag()));
        final GitLabProjectCreateMlMlflowApiMlflowRunPayload value =
                GitLabProjectCreateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags()).isEqualTo(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunTag()));
    }
}
