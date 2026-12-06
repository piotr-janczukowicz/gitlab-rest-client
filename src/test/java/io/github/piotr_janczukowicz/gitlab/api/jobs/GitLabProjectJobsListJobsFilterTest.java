package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsListJobsFilterTest {

    @Test
    void constructor_shouldCopyScope_whenSourceChanges() {
        final List<GitLabJobStatus> source = new ArrayList<>(List.of(GitLabJobStatus.CREATED));
        final GitLabProjectJobsListJobsFilter value = GitLabProjectJobsListJobsFilterBuilder.builder(
                        GitLabProjectJobsListJobsFilterBuilder.builder()
                                .scope(List.of(GitLabJobStatus.CREATED))
                                .ref("ref")
                                .build())
                .scope(source)
                .build();

        source.clear();

        assertThat(value.scope()).isEqualTo(List.of(GitLabJobStatus.CREATED));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectJobsListJobsFilter filter = GitLabProjectJobsListJobsFilterBuilder.builder()
                .scope(List.of(GitLabJobStatus.CREATED))
                .ref("ref")
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("scope[]", List.of("created")), Map.entry("ref", List.of("ref")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectJobsListJobsFilter filter = GitLabProjectJobsListJobsFilterBuilder.builder()
                .scope(List.of(GitLabJobStatus.CREATED))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("scope[]", List.of("created")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectJobsListJobsFilter filter = GitLabProjectJobsListJobsFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }
}
