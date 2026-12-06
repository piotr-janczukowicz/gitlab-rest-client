package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectSnippetsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetIsCopied() {
        final GitLabProjectSnippet fixture = ProjectSnippetsCatalogFixtures.projectSnippet();

        assertThat(GitLabProjectSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetsCreateFileIsCopied() {
        final GitLabProjectSnippetsCreateFile fixture = ProjectSnippetsCatalogFixtures.projectSnippetsCreateFile();

        assertThat(GitLabProjectSnippetsCreateFileBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetsCreatePayloadIsCopied() {
        final GitLabProjectSnippetsCreatePayload fixture =
                ProjectSnippetsCatalogFixtures.projectSnippetsCreatePayload();

        assertThat(GitLabProjectSnippetsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetsUpdateFileIsCopied() {
        final GitLabProjectSnippetsUpdateFile fixture = ProjectSnippetsCatalogFixtures.projectSnippetsUpdateFile();

        assertThat(GitLabProjectSnippetsUpdateFileBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSnippetsUpdatePayloadIsCopied() {
        final GitLabProjectSnippetsUpdatePayload fixture =
                ProjectSnippetsCatalogFixtures.projectSnippetsUpdatePayload();

        assertThat(GitLabProjectSnippetsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
