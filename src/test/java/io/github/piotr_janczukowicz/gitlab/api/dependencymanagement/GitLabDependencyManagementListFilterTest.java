package io.github.piotr_janczukowicz.gitlab.api.dependencymanagement;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyManagementListFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabDependencyManagementListFilterBuilder builder = GitLabDependencyManagementListFilterBuilder.builder(
                        GitLabDependencyManagementListFilterBuilder.builder()
                                .id("id")
                                .build())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseBlank_whenIdIsBlank() {
        final GitLabDependencyManagementListFilterBuilder builder = GitLabDependencyManagementListFilterBuilder.builder(
                        GitLabDependencyManagementListFilterBuilder.builder()
                                .id("id")
                                .build())
                .id(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDependencyManagementListFilter filter =
                GitLabDependencyManagementListFilterBuilder.builder().id("id").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("id", "id"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabDependencyManagementListFilter filter = GitLabDependencyManagementListFilter.of("id");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("id", "id"));
    }
}
