package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesListChangedPathsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFromIsBlank() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuse_whenFromIsTooShort() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromHasTheMinimumLength() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenFromIsTooLong() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromHasTheMaximumLength() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .from("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenToIsNull() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuseBlank_whenToIsBlank() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuse_whenToIsTooShort() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToHasTheMinimumLength() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenToIsTooLong() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToHasTheMaximumLength() {
        final GitLabProjectRepositoriesListChangedPathsFilterBuilder builder =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(
                                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .findRenames(true)
                                        .build())
                        .to("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesListChangedPathsFilter filter =
                GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                        .from("from")
                        .to("to")
                        .findRenames(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("from", "from"), Map.entry("to", "to"), Map.entry("find_renames", "true"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesListChangedPathsFilter filter =
                GitLabProjectRepositoriesListChangedPathsFilter.of("from", "to");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("from", "from"), Map.entry("to", "to"));
    }
}
