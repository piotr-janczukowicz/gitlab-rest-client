package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLabelsDeleteFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupLabelsDeleteFilterBuilder builder = GitLabGroupLabelsDeleteFilterBuilder.builder(
                        GitLabGroupLabelsDeleteFilterBuilder.builder()
                                .name("name")
                                .build())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseBlank_whenNameIsBlank() {
        final GitLabGroupLabelsDeleteFilterBuilder builder = GitLabGroupLabelsDeleteFilterBuilder.builder(
                        GitLabGroupLabelsDeleteFilterBuilder.builder()
                                .name("name")
                                .build())
                .name(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupLabelsDeleteFilter filter =
                GitLabGroupLabelsDeleteFilterBuilder.builder().name("name").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabGroupLabelsDeleteFilter filter = GitLabGroupLabelsDeleteFilter.of("name");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name", "name"));
    }
}
