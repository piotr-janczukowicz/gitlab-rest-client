package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPublishCatalogPayload(Map<String, Object> metadata) {
    public GitLabProjectPublishCatalogPayload {
        metadata = MapUtils.deepCopy(requireNonNull(metadata, "metadata"));
    }
}
