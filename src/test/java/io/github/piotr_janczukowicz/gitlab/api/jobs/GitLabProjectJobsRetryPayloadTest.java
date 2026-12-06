package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsRetryPayloadTest {

    @Test
    void constructor_shouldLeaveInputsNull_whenInputsIsNull() {
        final GitLabProjectJobsRetryPayload value = GitLabProjectJobsRetryPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsRetryPayload())
                .inputs(null)
                .build();

        assertThat(value.inputs()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenInputsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectJobsRetryPayload value = GitLabProjectJobsRetryPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsRetryPayload())
                .inputs(values)
                .build();

        assertThat(value.inputs()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyInputs_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectJobsRetryPayload value = GitLabProjectJobsRetryPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsRetryPayload())
                .inputs(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.inputs()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
