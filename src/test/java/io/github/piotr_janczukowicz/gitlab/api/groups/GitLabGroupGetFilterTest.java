package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupGetFilterTest {

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabGroupGetFilter value = GitLabGroupGetFilterBuilder.builder(GitLabGroupGetFilterBuilder.builder()
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .withProjects(true)
                        .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabGroupGetFilter value = GitLabGroupGetFilterBuilder.builder(GitLabGroupGetFilterBuilder.builder()
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .withProjects(true)
                        .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabGroupGetFilter value = GitLabGroupGetFilterBuilder.builder(GitLabGroupGetFilterBuilder.builder()
                        .withCustomAttributes(true)
                        .customAttributes(Map.of("key", "value"))
                        .withProjects(true)
                        .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupGetFilter filter = GitLabGroupGetFilterBuilder.builder()
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .withProjects(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"),
                        Map.entry("with_projects", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupGetFilter filter =
                GitLabGroupGetFilterBuilder.builder().withCustomAttributes(true).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("with_custom_attributes", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupGetFilter filter = GitLabGroupGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
