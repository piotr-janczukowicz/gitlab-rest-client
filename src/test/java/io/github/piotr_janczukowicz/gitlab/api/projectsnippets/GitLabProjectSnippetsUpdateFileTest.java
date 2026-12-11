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
}
