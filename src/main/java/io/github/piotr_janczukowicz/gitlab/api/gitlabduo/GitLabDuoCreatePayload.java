package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoCreatePayload(
        String diffs, String mrTitle, String mrDescription, Map<String, Object> filesContent) {

    public GitLabDuoCreatePayload {
        requireNonNull(diffs, "diffs");
        requireNonNull(mrTitle, "mrTitle");
        requireNonNull(mrDescription, "mrDescription");
        filesContent = MapUtils.deepCopy(requireNonNull(filesContent, "filesContent"));
    }
}
