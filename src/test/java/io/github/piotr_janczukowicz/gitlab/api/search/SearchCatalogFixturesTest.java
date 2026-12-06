package io.github.piotr_janczukowicz.gitlab.api.search;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SearchCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAiSemanticCodeGroupedResultIsCopied() {
        final GitLabAiSemanticCodeGroupedResult fixture = SearchCatalogFixtures.aiSemanticCodeGroupedResult();

        assertThat(GitLabAiSemanticCodeGroupedResultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSemanticCodeResponseIsCopied() {
        final GitLabAiSemanticCodeResponse fixture = SearchCatalogFixtures.aiSemanticCodeResponse();

        assertThat(GitLabAiSemanticCodeResponseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiSemanticCodeSnippetRangeIsCopied() {
        final GitLabAiSemanticCodeSnippetRange fixture = SearchCatalogFixtures.aiSemanticCodeSnippetRange();

        assertThat(GitLabAiSemanticCodeSnippetRangeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSearchListFilterIsCopied() {
        final GitLabGroupSearchListFilter fixture = SearchCatalogFixtures.groupSearchListFilter();

        assertThat(GitLabGroupSearchListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceSearchListFilterIsCopied() {
        final GitLabInstanceSearchListFilter fixture = SearchCatalogFixtures.instanceSearchListFilter();

        assertThat(GitLabInstanceSearchListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSearchGetSemanticFilterIsCopied() {
        final GitLabProjectSearchGetSemanticFilter fixture = SearchCatalogFixtures.projectSearchGetSemanticFilter();

        assertThat(GitLabProjectSearchGetSemanticFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSearchListFilterIsCopied() {
        final GitLabProjectSearchListFilter fixture = SearchCatalogFixtures.projectSearchListFilter();

        assertThat(GitLabProjectSearchListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
