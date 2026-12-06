package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesGetDivergingCommitsFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseBlank_whenFromIsBlank() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .from(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuse_whenFromIsTooLong() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .from("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFromHasTheMaximumLength() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .from("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenToIsNull() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .to(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuseBlank_whenToIsBlank() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .to(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("to");
    }

    @Test
    void constructor_shouldRefuse_whenToIsTooLong() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .to("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenToHasTheMaximumLength() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .to("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMaxCountIsBelowTheMinimum() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .maxCount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMaxCountIsTheMinimum() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder builder =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(
                                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                                        .from("from")
                                        .to("to")
                                        .maxCount(1)
                                        .build())
                        .maxCount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilter filter =
                GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                        .from("from")
                        .to("to")
                        .maxCount(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("from", "from"), Map.entry("to", "to"), Map.entry("max_count", "1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilter filter =
                GitLabProjectRepositoriesGetDivergingCommitsFilter.of("from", "to");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("from", "from"), Map.entry("to", "to"));
    }
}
