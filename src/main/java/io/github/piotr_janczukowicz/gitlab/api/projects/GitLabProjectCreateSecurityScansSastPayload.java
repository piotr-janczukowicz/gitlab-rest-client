package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectCreateSecurityScansSastPayload(String filePath, String content) {
    public GitLabProjectCreateSecurityScansSastPayload {
        requireNonNull(filePath, "filePath");
        requireNonNull(content, "content");
    }
}
