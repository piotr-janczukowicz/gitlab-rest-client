package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder.builder()
                        .name("name")
                        .alias("alias")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"), Map.entry("alias", "alias"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilterBuilder.builder()
                        .name("name")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRegisteredModelsAliasFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
