package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestContextCommitsDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenCommitsIsNull() {
        final GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder builder =
                GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder(
                                GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder()
                                        .commits(List.of("commit"))
                                        .build())
                        .commits(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("commits");
    }

    @Test
    void constructor_shouldCopyCommits_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestContextCommitsDeleteFilter value =
                GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder(
                                GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder()
                                        .commits(List.of("commit"))
                                        .build())
                        .commits(source)
                        .build();

        source.clear();

        assertThat(value.commits()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectMergeRequestContextCommitsDeleteFilter filter =
                GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder()
                        .commits(List.of("commit"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("commits", "commit"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectMergeRequestContextCommitsDeleteFilter filter =
                GitLabProjectMergeRequestContextCommitsDeleteFilter.of(List.of("commit"));

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("commits", "commit"));
    }
}
