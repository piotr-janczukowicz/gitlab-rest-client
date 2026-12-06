package io.github.piotr_janczukowicz.gitlab.api.grouprepositorystoragemoves;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupRepositoryStorageMovesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupRepositoryStorageMovesCreatePayloadIsCopied() {
        final GitLabGroupRepositoryStorageMovesCreatePayload fixture =
                GroupRepositoryStorageMovesCatalogFixtures.groupRepositoryStorageMovesCreatePayload();

        assertThat(GitLabGroupRepositoryStorageMovesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
