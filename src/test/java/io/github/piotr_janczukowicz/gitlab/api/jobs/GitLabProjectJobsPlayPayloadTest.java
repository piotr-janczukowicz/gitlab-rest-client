package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsPlayPayloadTest {

    @Test
    void constructor_shouldCopyJobVariablesAttributes_whenSourceChanges() {
        final List<GitLabProjectJobsPlayJobVariablesAttribute> source =
                new ArrayList<>(List.of(JobsCatalogFixtures.projectJobsPlayJobVariablesAttribute()));
        final GitLabProjectJobsPlayPayload value = GitLabProjectJobsPlayPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsPlayPayload())
                .jobVariablesAttributes(source)
                .build();

        source.clear();

        assertThat(value.jobVariablesAttributes())
                .isEqualTo(List.of(JobsCatalogFixtures.projectJobsPlayJobVariablesAttribute()));
    }

    @Test
    void constructor_shouldLeaveJobInputsNull_whenJobInputsIsNull() {
        final GitLabProjectJobsPlayPayload value = GitLabProjectJobsPlayPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsPlayPayload())
                .jobInputs(null)
                .build();

        assertThat(value.jobInputs()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenJobInputsHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectJobsPlayPayload value = GitLabProjectJobsPlayPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsPlayPayload())
                .jobInputs(values)
                .build();

        assertThat(value.jobInputs()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyJobInputs_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectJobsPlayPayload value = GitLabProjectJobsPlayPayloadBuilder.builder(
                        JobsCatalogFixtures.projectJobsPlayPayload())
                .jobInputs(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.jobInputs()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }
}
