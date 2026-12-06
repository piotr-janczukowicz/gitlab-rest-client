package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter filter =
                GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilterBuilder.builder()
                        .name("name")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter filter =
                GitLabProjectDeleteMlMlflowApiMlflowRegisteredModelsDeleteFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
