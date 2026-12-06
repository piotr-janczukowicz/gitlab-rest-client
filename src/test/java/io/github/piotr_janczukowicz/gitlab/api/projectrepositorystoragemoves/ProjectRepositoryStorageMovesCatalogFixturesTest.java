package io.github.piotr_janczukowicz.gitlab.api.projectrepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectRepositoryStorageMovesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryStorageMovesCreatePayloadIsCopied() {
        final GitLabProjectRepositoryStorageMovesCreatePayload fixture =
                ProjectRepositoryStorageMovesCatalogFixtures.projectRepositoryStorageMovesCreatePayload();

        assertThat(GitLabProjectRepositoryStorageMovesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
