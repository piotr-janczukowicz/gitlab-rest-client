package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeleteMlMlflowApiMlflowRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunIdIsNull() {
        final GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder builder =
                GitLabProjectDeleteMlMlflowApiMlflowRunPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowRunPayload())
                        .runId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runId");
    }
}
