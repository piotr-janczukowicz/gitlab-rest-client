package io.github.piotr_janczukowicz.gitlab.api.projectrepositorystoragemoves;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryStorageMovesCreatePayload(
        String sourceStorageName, @Nullable String destinationStorageName) {
    public GitLabProjectRepositoryStorageMovesCreatePayload {
        requireNonNull(sourceStorageName, "sourceStorageName");
        requireMinLength(sourceStorageName, 1, "sourceStorageName");
    }
}
