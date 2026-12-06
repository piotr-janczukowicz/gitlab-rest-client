package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesListTreeFilterTest {

    @Test
    void constructor_shouldRefuse_whenRefIsTooLong() {
        final GitLabProjectRepositoriesListTreeFilterBuilder builder =
                GitLabProjectRepositoriesListTreeFilterBuilder.builder(
                                GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                                        .ref("ref")
                                        .path("path")
                                        .recursive(true)
                                        .withLastCommit(true)
                                        .pageToken("page_token")
                                        .build())
                        .ref("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMaximumLength() {
        final GitLabProjectRepositoriesListTreeFilterBuilder builder =
                GitLabProjectRepositoriesListTreeFilterBuilder.builder(
                                GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                                        .ref("ref")
                                        .path("path")
                                        .recursive(true)
                                        .withLastCommit(true)
                                        .pageToken("page_token")
                                        .build())
                        .ref("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPathIsTooLong() {
        final GitLabProjectRepositoriesListTreeFilterBuilder builder =
                GitLabProjectRepositoriesListTreeFilterBuilder.builder(
                                GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                                        .ref("ref")
                                        .path("path")
                                        .recursive(true)
                                        .withLastCommit(true)
                                        .pageToken("page_token")
                                        .build())
                        .path("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPathHasTheMaximumLength() {
        final GitLabProjectRepositoriesListTreeFilterBuilder builder =
                GitLabProjectRepositoriesListTreeFilterBuilder.builder(
                                GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                                        .ref("ref")
                                        .path("path")
                                        .recursive(true)
                                        .withLastCommit(true)
                                        .pageToken("page_token")
                                        .build())
                        .path("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenPageTokenIsACredential() {
        final GitLabProjectRepositoriesListTreeFilter value = GitLabProjectRepositoriesListTreeFilterBuilder.builder(
                        GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                                .ref("ref")
                                .path("path")
                                .recursive(true)
                                .withLastCommit(true)
                                .pageToken("page_token")
                                .build())
                .pageToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("pageToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.pageToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesListTreeFilter filter = GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                .ref("ref")
                .path("path")
                .recursive(true)
                .withLastCommit(true)
                .pageToken("page_token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "ref"),
                        Map.entry("path", "path"),
                        Map.entry("recursive", "true"),
                        Map.entry("with_last_commit", "true"),
                        Map.entry("page_token", "page_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectRepositoriesListTreeFilter filter = GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                .ref("ref")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectRepositoriesListTreeFilter filter = GitLabProjectRepositoriesListTreeFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
