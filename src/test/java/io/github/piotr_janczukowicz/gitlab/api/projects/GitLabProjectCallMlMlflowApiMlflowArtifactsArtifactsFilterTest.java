package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter filter =
                GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilterBuilder.builder()
                        .path("path")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("path", "path"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter filter =
                GitLabProjectCallMlMlflowApiMlflowArtifactsArtifactsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
