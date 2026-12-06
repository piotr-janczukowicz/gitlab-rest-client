package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabExperimentsDeleteAssignmentFilterTest {

    @Test
    void constructor_shouldLeaveContextNull_whenContextIsNull() {
        final GitLabExperimentsDeleteAssignmentFilter value = GitLabExperimentsDeleteAssignmentFilterBuilder.builder(
                        GitLabExperimentsDeleteAssignmentFilterBuilder.builder()
                                .context(Map.of("key", "value"))
                                .build())
                .context(null)
                .build();

        assertThat(value.context()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenContextHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabExperimentsDeleteAssignmentFilter value = GitLabExperimentsDeleteAssignmentFilterBuilder.builder(
                        GitLabExperimentsDeleteAssignmentFilterBuilder.builder()
                                .context(Map.of("key", "value"))
                                .build())
                .context(values)
                .build();

        assertThat(value.context()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyContext_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabExperimentsDeleteAssignmentFilter value = GitLabExperimentsDeleteAssignmentFilterBuilder.builder(
                        GitLabExperimentsDeleteAssignmentFilterBuilder.builder()
                                .context(Map.of("key", "value"))
                                .build())
                .context(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.context()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabExperimentsDeleteAssignmentFilter filter = GitLabExperimentsDeleteAssignmentFilterBuilder.builder()
                .context(Map.of("key", "value"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("context[key]", "value"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabExperimentsDeleteAssignmentFilter filter = GitLabExperimentsDeleteAssignmentFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
