package io.github.piotr_janczukowicz.gitlab.api.environments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectEnvironmentsListFilterTest {

    @Test
    void constructor_shouldRefuse_whenSearchIsTooShort() {
        final GitLabProjectEnvironmentsListFilterBuilder builder = GitLabProjectEnvironmentsListFilterBuilder.builder(
                        GitLabProjectEnvironmentsListFilterBuilder.builder()
                                .name("name")
                                .search("search")
                                .states(GitLabProjectEnvironmentsListStates.STOPPED)
                                .build())
                .search("x".repeat(2));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSearchHasTheMinimumLength() {
        final GitLabProjectEnvironmentsListFilterBuilder builder = GitLabProjectEnvironmentsListFilterBuilder.builder(
                        GitLabProjectEnvironmentsListFilterBuilder.builder()
                                .name("name")
                                .search("search")
                                .states(GitLabProjectEnvironmentsListStates.STOPPED)
                                .build())
                .search("x".repeat(3));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectEnvironmentsListFilter filter = GitLabProjectEnvironmentsListFilterBuilder.builder()
                .name("name")
                .search("search")
                .states(GitLabProjectEnvironmentsListStates.STOPPED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("name", "name"), Map.entry("search", "search"), Map.entry("states", "stopped"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectEnvironmentsListFilter filter = GitLabProjectEnvironmentsListFilterBuilder.builder()
                .name("name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectEnvironmentsListFilter filter = GitLabProjectEnvironmentsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
