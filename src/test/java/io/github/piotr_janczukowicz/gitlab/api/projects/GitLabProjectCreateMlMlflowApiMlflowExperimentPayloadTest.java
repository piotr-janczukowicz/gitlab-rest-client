package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder builder =
                GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final List<GitLabProjectCreateMlMlflowApiMlflowExperimentTag> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentTag()));
        final GitLabProjectCreateMlMlflowApiMlflowExperimentPayload value =
                GitLabProjectCreateMlMlflowApiMlflowExperimentPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowExperimentTag()));
    }
}
