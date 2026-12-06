package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadTest {

    @Test
    void constructor_shouldCopyTags_whenSourceChanges() {
        final List<GitLabProjectCreateMlMlflowApiMlflowModelVersionTag> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionTag()));
        final GitLabProjectCreateMlMlflowApiMlflowModelVersionPayload value =
                GitLabProjectCreateMlMlflowApiMlflowModelVersionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionPayload())
                        .tags(source)
                        .build();

        source.clear();

        assertThat(value.tags())
                .isEqualTo(List.of(ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowModelVersionTag()));
    }
}
