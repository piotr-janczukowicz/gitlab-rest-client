package io.github.piotr_janczukowicz.gitlab.api.analytics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyticsGetIssuesCountFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabAnalyticsGetIssuesCountFilterBuilder builder = GitLabAnalyticsGetIssuesCountFilterBuilder.builder(
                        GitLabAnalyticsGetIssuesCountFilterBuilder.builder()
                                .groupPath("group_path")
                                .build())
                .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseBlank_whenGroupPathIsBlank() {
        final GitLabAnalyticsGetIssuesCountFilterBuilder builder = GitLabAnalyticsGetIssuesCountFilterBuilder.builder(
                        GitLabAnalyticsGetIssuesCountFilterBuilder.builder()
                                .groupPath("group_path")
                                .build())
                .groupPath(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabAnalyticsGetIssuesCountFilter filter = GitLabAnalyticsGetIssuesCountFilterBuilder.builder()
                .groupPath("group_path")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_path", "group_path"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabAnalyticsGetIssuesCountFilter filter = GitLabAnalyticsGetIssuesCountFilter.of("group_path");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_path", "group_path"));
    }
}
