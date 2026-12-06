package io.github.piotr_janczukowicz.gitlab.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSearchGetSemanticFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuse_whenQIsTooShort() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQHasTheMinimumLength() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenQIsTooLong() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q("x".repeat(1001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenQHasTheMaximumLength() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .q("x".repeat(1000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDirectoryPathIsTooLong() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .directoryPath("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDirectoryPathHasTheMaximumLength() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .directoryPath("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenKnnIsBelowTheMinimum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .knn(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenKnnIsTheMinimum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .knn(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenKnnIsAboveTheMaximum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .knn(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenKnnIsTheMaximum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .knn(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLimitIsBelowTheMinimum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .limit(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLimitIsTheMinimum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .limit(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLimitIsAboveTheMaximum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .limit(101);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLimitIsTheMaximum() {
        final GitLabProjectSearchGetSemanticFilterBuilder builder = GitLabProjectSearchGetSemanticFilterBuilder.builder(
                        GitLabProjectSearchGetSemanticFilterBuilder.builder()
                                .q("q")
                                .directoryPath("directory_path")
                                .knn(1)
                                .limit(1)
                                .build())
                .limit(100);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectSearchGetSemanticFilter filter = GitLabProjectSearchGetSemanticFilterBuilder.builder()
                .q("q")
                .directoryPath("directory_path")
                .knn(1)
                .limit(1)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("q", "q"),
                        Map.entry("directory_path", "directory_path"),
                        Map.entry("knn", "1"),
                        Map.entry("limit", "1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectSearchGetSemanticFilter filter = GitLabProjectSearchGetSemanticFilter.of("q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }
}
