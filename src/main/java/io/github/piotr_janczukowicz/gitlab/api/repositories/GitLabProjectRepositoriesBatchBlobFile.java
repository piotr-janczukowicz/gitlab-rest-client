package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesBatchBlobFile(
        String path, @Nullable String ref) {
    public GitLabProjectRepositoriesBatchBlobFile {
        requireNonNull(path, "path");
    }
}
