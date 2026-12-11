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
}
