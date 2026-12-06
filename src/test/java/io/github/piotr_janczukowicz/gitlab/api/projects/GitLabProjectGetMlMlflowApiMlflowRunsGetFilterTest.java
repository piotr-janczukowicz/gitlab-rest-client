package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectGetMlMlflowApiMlflowRunsGetFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRunIdIsNull() {
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder()
                                        .runId("run_id")
                                        .runUuid("run_uuid")
                                        .build())
                        .runId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runId");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRunIdIsBlank() {
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder builder =
                GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder(
                                GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder()
                                        .runId("run_id")
                                        .runUuid("run_uuid")
                                        .build())
                        .runId(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("runId");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRunsGetFilterBuilder.builder()
                        .runId("run_id")
                        .runUuid("run_uuid")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("run_id", "run_id"), Map.entry("run_uuid", "run_uuid"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectGetMlMlflowApiMlflowRunsGetFilter filter =
                GitLabProjectGetMlMlflowApiMlflowRunsGetFilter.of("run_id");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("run_id", "run_id"));
    }
}
