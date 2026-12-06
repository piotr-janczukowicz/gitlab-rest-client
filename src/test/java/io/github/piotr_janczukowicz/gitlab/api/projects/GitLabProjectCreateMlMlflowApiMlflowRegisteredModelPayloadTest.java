package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder builder =
                GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final List<GitLabProjectCreateMlMlflowApiMlflowRegisteredModelTag> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelTag()));
        final GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayload value =
                GitLabProjectCreateMlMlflowApiMlflowRegisteredModelPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRegisteredModelTag()));
    }
}
