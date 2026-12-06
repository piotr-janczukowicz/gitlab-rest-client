package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSnippetsCreateFileTest {

    @Test
    void constructor_shouldRefuseNull_whenFilePathIsNull() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .filePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filePath");
    }

    @Test
    void constructor_shouldRefuse_whenFilePathIsTooShort() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .filePath("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilePathHasTheMinimumLength() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .filePath("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabCodeSnippetsCreateFileBuilder builder = GitLabCodeSnippetsCreateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsCreateFile())
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
