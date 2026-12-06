package io.github.piotr_janczukowicz.gitlab.api.importrepositoryfromgithub;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ImportRepositoryFromGitHubCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenImportRepositoryFromGitHubCancelPayloadIsCopied() {
        final GitLabImportRepositoryFromGitHubCancelPayload fixture =
                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCancelPayload();

        assertThat(GitLabImportRepositoryFromGitHubCancelPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportRepositoryFromGitHubCreateGistPayloadIsCopied() {
        final GitLabImportRepositoryFromGitHubCreateGistPayload fixture =
                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreateGistPayload();

        assertThat(GitLabImportRepositoryFromGitHubCreateGistPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportRepositoryFromGitHubCreatePayloadIsCopied() {
        final GitLabImportRepositoryFromGitHubCreatePayload fixture =
                ImportRepositoryFromGitHubCatalogFixtures.importRepositoryFromGitHubCreatePayload();

        assertThat(GitLabImportRepositoryFromGitHubCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
