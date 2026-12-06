package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSnippetsUpdateFileTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabProjectSnippetsUpdateFileBuilder builder = GitLabProjectSnippetsUpdateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuse_whenContentIsTooShort() {
        final GitLabProjectSnippetsUpdateFileBuilder builder = GitLabProjectSnippetsUpdateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile())
                .content("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContentHasTheMinimumLength() {
        final GitLabProjectSnippetsUpdateFileBuilder builder = GitLabProjectSnippetsUpdateFileBuilder.builder(
                        ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile())
                .content("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
