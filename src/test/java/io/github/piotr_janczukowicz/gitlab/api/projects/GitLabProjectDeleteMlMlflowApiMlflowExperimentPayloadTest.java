package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenExperimentIdIsNull() {
        final GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder builder =
                GitLabProjectDeleteMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectDeleteMlMlflowApiMlflowExperimentPayload())
                        .experimentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("experimentId");
    }
}
