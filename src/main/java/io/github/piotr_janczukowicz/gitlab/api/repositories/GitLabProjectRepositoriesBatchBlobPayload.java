package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoriesBatchBlobPayload(List<GitLabProjectRepositoriesBatchBlobFile> files) {
    public GitLabProjectRepositoriesBatchBlobPayload {
        files = ListUtils.copyOf(requireSizeAtMost(files, 20, "files"), "files");
    }
}
