package io.github.piotr_janczukowicz.gitlab.api.projectrepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoryStorageMovesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceStorageNameIsNull() {
        final GitLabProjectRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabProjectRepositoryStorageMovesCreatePayloadBuilder.builder(
                                ProjectRepositoryStorageMovesCatalogFixtures
                                        .projectRepositoryStorageMovesCreatePayload())
                        .sourceStorageName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceStorageName");
    }

    @Test
    void constructor_shouldRefuse_whenSourceStorageNameIsTooShort() {
        final GitLabProjectRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabProjectRepositoryStorageMovesCreatePayloadBuilder.builder(
                                ProjectRepositoryStorageMovesCatalogFixtures
                                        .projectRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSourceStorageNameHasTheMinimumLength() {
        final GitLabProjectRepositoryStorageMovesCreatePayloadBuilder builder =
                GitLabProjectRepositoryStorageMovesCreatePayloadBuilder.builder(
                                ProjectRepositoryStorageMovesCatalogFixtures
                                        .projectRepositoryStorageMovesCreatePayload())
                        .sourceStorageName("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
