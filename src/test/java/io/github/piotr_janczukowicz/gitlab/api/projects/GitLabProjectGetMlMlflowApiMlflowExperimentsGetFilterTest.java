package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilterBuilder.builder()
                        .experimentId("experiment_id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("experiment_id", "experiment_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowExperimentsGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
