package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetFilterTest {

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabProjectGetFilter value = GitLabProjectGetFilterBuilder.builder(
                        GitLabProjectGetFilterBuilder.builder()
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .license(true)
                                .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectGetFilter value = GitLabProjectGetFilterBuilder.builder(
                        GitLabProjectGetFilterBuilder.builder()
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .license(true)
                                .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectGetFilter value = GitLabProjectGetFilterBuilder.builder(
                        GitLabProjectGetFilterBuilder.builder()
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .license(true)
                                .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetFilter filter = GitLabProjectGetFilterBuilder.builder()
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .license(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("statistics", "true"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"),
                        Map.entry("license", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectGetFilter filter =
                GitLabProjectGetFilterBuilder.builder().statistics(true).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("statistics", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGetFilter filter = GitLabProjectGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
