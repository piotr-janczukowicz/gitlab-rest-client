package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineRefTriggerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectPipelineRefTriggerPayloadBuilder builder =
                GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldLeaveVariablesNull_whenVariablesIsNull() {
        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .variables(null)
                .build();

        assertThat(value.variables()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenVariablesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .variables(values)
                .build();

        assertThat(value.variables()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyVariables_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .variables(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.variables()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldLeaveInputsNull_whenInputsIsNull() {
        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .inputs(null)
                .build();

        assertThat(value.inputs()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenInputsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .inputs(values)
                .build();

        assertThat(value.inputs()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .inputs(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.inputs()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectPipelineRefTriggerPayload value = GitLabProjectPipelineRefTriggerPayloadBuilder.builder(
                        ProjectsCatalogFixtures.projectPipelineRefTriggerPayload())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
