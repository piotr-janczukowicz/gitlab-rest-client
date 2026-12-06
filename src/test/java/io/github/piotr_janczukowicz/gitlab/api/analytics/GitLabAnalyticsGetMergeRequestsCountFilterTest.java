package io.github.piotr_janczukowicz.gitlab.api.analytics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAnalyticsGetMergeRequestsCountFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabAnalyticsGetMergeRequestsCountFilterBuilder builder =
                GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder(
                                GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder()
                                        .groupPath("group_path")
                                        .build())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseBlank_whenGroupPathIsBlank() {
        final GitLabAnalyticsGetMergeRequestsCountFilterBuilder builder =
                GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder(
                                GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder()
                                        .groupPath("group_path")
                                        .build())
                        .groupPath(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabAnalyticsGetMergeRequestsCountFilter filter =
                GitLabAnalyticsGetMergeRequestsCountFilterBuilder.builder()
                        .groupPath("group_path")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_path", "group_path"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabAnalyticsGetMergeRequestsCountFilter filter =
                GitLabAnalyticsGetMergeRequestsCountFilter.of("group_path");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("group_path", "group_path"));
    }
}
