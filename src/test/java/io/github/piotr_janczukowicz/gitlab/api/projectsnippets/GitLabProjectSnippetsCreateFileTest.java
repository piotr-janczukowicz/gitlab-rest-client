package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSnippetsCreateFileTest {

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }

    @Test
    void constructor_shouldRefuse_whenFilePathIsTooShort() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .filePath("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilePathHasTheMinimumLength() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .filePath("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabProjectSnippetsCreateFileBuilder builder = GitLabProjectSnippetsCreateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile())
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
