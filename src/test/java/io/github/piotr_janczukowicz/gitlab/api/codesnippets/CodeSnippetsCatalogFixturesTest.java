package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CodeSnippetsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsCreateFileIsCopied() {
        final GitLabCodeSnippetsCreateFile fixture = CodeSnippetsCatalogFixtures.codeSnippetsCreateFile();

        assertThat(GitLabCodeSnippetsCreateFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsCreatePayloadIsCopied() {
        final GitLabCodeSnippetsCreatePayload fixture = CodeSnippetsCatalogFixtures.codeSnippetsCreatePayload();

        assertThat(GitLabCodeSnippetsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsCreateRepositoryStorageMovePayloadIsCopied() {
        final GitLabCodeSnippetsCreateRepositoryStorageMovePayload fixture =
                CodeSnippetsCatalogFixtures.codeSnippetsCreateRepositoryStorageMovePayload();

        assertThat(GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsListAllFilterIsCopied() {
        final GitLabCodeSnippetsListAllFilter fixture = CodeSnippetsCatalogFixtures.codeSnippetsListAllFilter();

        assertThat(GitLabCodeSnippetsListAllFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsListFilterIsCopied() {
        final GitLabCodeSnippetsListFilter fixture = CodeSnippetsCatalogFixtures.codeSnippetsListFilter();

        assertThat(GitLabCodeSnippetsListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsListPublicFilterIsCopied() {
        final GitLabCodeSnippetsListPublicFilter fixture = CodeSnippetsCatalogFixtures.codeSnippetsListPublicFilter();

        assertThat(GitLabCodeSnippetsListPublicFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsUpdateFileIsCopied() {
        final GitLabCodeSnippetsUpdateFile fixture = CodeSnippetsCatalogFixtures.codeSnippetsUpdateFile();

        assertThat(GitLabCodeSnippetsUpdateFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCodeSnippetsUpdatePayloadIsCopied() {
        final GitLabCodeSnippetsUpdatePayload fixture = CodeSnippetsCatalogFixtures.codeSnippetsUpdatePayload();

        assertThat(GitLabCodeSnippetsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPersonalSnippetIsCopied() {
        final GitLabPersonalSnippet fixture = CodeSnippetsCatalogFixtures.personalSnippet();

        assertThat(GitLabPersonalSnippetBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
