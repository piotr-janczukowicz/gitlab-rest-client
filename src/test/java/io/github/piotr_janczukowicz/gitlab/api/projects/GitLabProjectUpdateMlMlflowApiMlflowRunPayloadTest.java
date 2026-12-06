package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectUpdateMlMlflowApiMlflowRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunIdIsNull() {
        final GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload())
                        .runId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runId");
    }

    @Test
    void constructor_shouldRefuse_whenEndTimeIsFinerThanItsUnit() {
        final GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload())
                        .endTime(Instant.ofEpochMilli(0).plusNanos(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenEndTimeIsAWholeNumberOfItsUnit() {
        final GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectUpdateMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateMlMlflowApiMlflowRunPayload())
                        .endTime(Instant.ofEpochMilli(0));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
