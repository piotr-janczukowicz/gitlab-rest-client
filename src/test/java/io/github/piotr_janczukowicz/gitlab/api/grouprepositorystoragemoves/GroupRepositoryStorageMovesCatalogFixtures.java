package io.github.piotr_janczukowicz.gitlab.api.grouprepositorystoragemoves;

public final class GroupRepositoryStorageMovesCatalogFixtures {

    private GroupRepositoryStorageMovesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupRepositoryStorageMovesCreatePayload groupRepositoryStorageMovesCreatePayload() {
        return GitLabGroupRepositoryStorageMovesCreatePayloadBuilder.builder()
                .sourceStorageName("source_storage_name")
                .destinationStorageName("destination_storage_name")
                .build();
    }
}
