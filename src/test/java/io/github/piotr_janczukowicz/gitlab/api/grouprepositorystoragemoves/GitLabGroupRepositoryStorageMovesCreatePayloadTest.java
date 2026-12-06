package io.github.piotr_janczukowicz.gitlab.api.grouprepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupRepositoryStorageMovesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceStorageNameIsNull() {
        final GitLabGroupRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabGroupRepositoryStorageMovesCreatePayloadBuilder.builder(
                                GroupRepositoryStorageMovesCatalogFixtures.groupRepositoryStorageMovesCreatePayload())
                        .sourceStorageName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceStorageName");
    }

    @Test
    void constructor_shouldRefuse_whenSourceStorageNameIsTooShort() {
        final GitLabGroupRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabGroupRepositoryStorageMovesCreatePayloadBuilder.builder(
                                GroupRepositoryStorageMovesCatalogFixtures.groupRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSourceStorageNameHasTheMinimumLength() {
        final GitLabGroupRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabGroupRepositoryStorageMovesCreatePayloadBuilder.builder(
                                GroupRepositoryStorageMovesCatalogFixtures.groupRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
