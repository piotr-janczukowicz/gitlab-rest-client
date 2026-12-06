package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoryFilesListBlameFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRefIsBlank() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .ref(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuse_whenRefIsTooShort() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .ref("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMinimumLength() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .ref("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRangeStartIsBelowTheMinimum() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .rangeStart(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRangeStartIsTheMinimum() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .rangeStart(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRangeEndIsBelowTheMinimum() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .rangeEnd(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRangeEndIsTheMinimum() {
        final GitLabProjectRepositoryFilesListBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .rangeStart(1)
                                        .rangeEnd(1)
                                        .build())
                        .rangeEnd(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoryFilesListBlameFilter filter =
                GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                        .ref("ref")
                        .rangeStart(1)
                        .rangeEnd(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("ref", "ref"), Map.entry("range[start]", "1"), Map.entry("range[end]", "1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoryFilesListBlameFilter filter =
                GitLabProjectRepositoryFilesListBlameFilter.of("ref", 1, 1);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("ref", "ref"), Map.entry("range[start]", "1"), Map.entry("range[end]", "1"));
    }
}
