package io.github.piotr_janczukowicz.gitlab.api.snippetrepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetRepositoryStorageMovesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceStorageNameIsNull() {
        final GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder.builder(
                                SnippetRepositoryStorageMovesCatalogFixtures
                                        .snippetRepositoryStorageMovesCreatePayload())
                        .sourceStorageName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceStorageName");
    }

    @Test
    void constructor_shouldRefuse_whenSourceStorageNameIsTooShort() {
        final GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder.builder(
                                SnippetRepositoryStorageMovesCatalogFixtures
                                        .snippetRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSourceStorageNameHasTheMinimumLength() {
        final GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabSnippetRepositoryStorageMovesCreatePayloadBuilder.builder(
                                SnippetRepositoryStorageMovesCatalogFixtures
                                        .snippetRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
