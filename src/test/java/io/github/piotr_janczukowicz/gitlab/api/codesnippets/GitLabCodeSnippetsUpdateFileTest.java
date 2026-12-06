package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSnippetsUpdateFileTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabCodeSnippetsUpdateFileBuilder builder = GitLabCodeSnippetsUpdateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsUpdateFile())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabCodeSnippetsUpdateFileBuilder builder = GitLabCodeSnippetsUpdateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsUpdateFile())
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabCodeSnippetsUpdateFileBuilder builder = GitLabCodeSnippetsUpdateFileBuilder.builder(
                        CodeSnippetsCatalogFixtures.codeSnippetsUpdateFile())
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
