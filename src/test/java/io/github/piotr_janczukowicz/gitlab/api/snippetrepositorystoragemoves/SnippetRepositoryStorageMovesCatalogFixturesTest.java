package io.github.piotr_janczukowicz.gitlab.api.snippetrepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SnippetRepositoryStorageMovesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSnippetRepositoryStorageMovesCreatePayloadIsCopied() {
        final GitLabSnippetRepositoryStorageMovesCreatePayload fixture =
                SnippetRepositoryStorageMovesCatalogFixtures.snippetRepositoryStorageMovesCreatePayload();

        assertThat(GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
