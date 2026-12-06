package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesListDiffStatsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFromIsBlank() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .from(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuse_whenFromIsTooLong() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .from("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromHasTheMaximumLength() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .from("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenToIsNull() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .to(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuseBlank_whenToIsBlank() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .to(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuse_whenToIsTooLong() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .to("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToHasTheMaximumLength() {
        final GitLabProjectRepositoriesListDiffStatsFilterBuilder builder =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(
                                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .build())
                        .to("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesListDiffStatsFilter filter =
                GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                        .from("from")
                        .to("to")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("from", "from"), Map.entry("to", "to"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesListDiffStatsFilter filter =
                GitLabProjectRepositoriesListDiffStatsFilter.of("from", "to");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("from", "from"), Map.entry("to", "to"));
    }
}
