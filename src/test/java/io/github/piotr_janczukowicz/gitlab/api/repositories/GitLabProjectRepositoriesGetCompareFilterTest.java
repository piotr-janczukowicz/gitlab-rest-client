package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesGetCompareFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitLabProjectRepositoriesGetCompareFilterBuilder builder =
                GitLabProjectRepositoriesGetCompareFilterBuilder.builder(
                                GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .fromProjectId(3_000_000_000L)
                                        .straight(true)
                                        .unidiff(true)
                                        .build())
                        .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFromIsBlank() {
        final GitLabProjectRepositoriesGetCompareFilterBuilder builder =
                GitLabProjectRepositoriesGetCompareFilterBuilder.builder(
                                GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .fromProjectId(3_000_000_000L)
                                        .straight(true)
                                        .unidiff(true)
                                        .build())
                        .from(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseNull_whenToIsNull() {
        final GitLabProjectRepositoriesGetCompareFilterBuilder builder =
                GitLabProjectRepositoriesGetCompareFilterBuilder.builder(
                                GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .fromProjectId(3_000_000_000L)
                                        .straight(true)
                                        .unidiff(true)
                                        .build())
                        .to(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuseBlank_whenToIsBlank() {
        final GitLabProjectRepositoriesGetCompareFilterBuilder builder =
                GitLabProjectRepositoriesGetCompareFilterBuilder.builder(
                                GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .fromProjectId(3_000_000_000L)
                                        .straight(true)
                                        .unidiff(true)
                                        .build())
                        .to(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("to");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesGetCompareFilter filter =
                GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                        .from("from")
                        .to("to")
                        .fromProjectId(3_000_000_000L)
                        .straight(true)
                        .unidiff(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("from", "from"),
                        Map.entry("to", "to"),
                        Map.entry("from_project_id", "3000000000"),
                        Map.entry("straight", "true"),
                        Map.entry("unidiff", "true"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesGetCompareFilter filter =
                GitLabProjectRepositoriesGetCompareFilter.of("from", "to");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("from", "from"), Map.entry("to", "to"));
    }
}
