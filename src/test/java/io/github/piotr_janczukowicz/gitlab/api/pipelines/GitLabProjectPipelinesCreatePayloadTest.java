package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelinesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabProjectPipelinesCreatePayloadBuilder builder = GitLabProjectPipelinesCreatePayloadBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreatePayload())
                .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldCopyVariables_whenSourceChanges() {
        final List<GitLabProjectPipelinesCreateVariable> source =
                new ArrayList<>(List.of(PipelinesCatalogFixtures.projectPipelinesCreateVariable()));
        final GitLabProjectPipelinesCreatePayload value = GitLabProjectPipelinesCreatePayloadBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreatePayload())
                .variables(source)
                .build();

        source.clear();

        assertThat(value.variables()).isEqualTo(List.of(PipelinesCatalogFixtures.projectPipelinesCreateVariable()));
    }

    @Test
    void constructor_shouldLeaveInputsNull_whenInputsIsNull() {
        final GitLabProjectPipelinesCreatePayload value = GitLabProjectPipelinesCreatePayloadBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreatePayload())
                .inputs(null)
                .build();

        assertThat(value.inputs()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenInputsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectPipelinesCreatePayload value = GitLabProjectPipelinesCreatePayloadBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreatePayload())
                .inputs(values)
                .build();

        assertThat(value.inputs()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectPipelinesCreatePayload value = GitLabProjectPipelinesCreatePayloadBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreatePayload())
                .inputs(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.inputs()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
