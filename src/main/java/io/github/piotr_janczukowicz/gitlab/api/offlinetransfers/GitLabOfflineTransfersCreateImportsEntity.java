package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsEntity(
        GitLabOfflineTransfersCreateImportsEntitySourceType sourceType,
        String sourceFullPath,
        String destinationNamespace,
        @Nullable String destinationSlug) {
    public GitLabOfflineTransfersCreateImportsEntity {
        requireNonNull(sourceType, "sourceType");
        requireNonNull(sourceFullPath, "sourceFullPath");
        requireNonNull(destinationNamespace, "destinationNamespace");
    }
}
