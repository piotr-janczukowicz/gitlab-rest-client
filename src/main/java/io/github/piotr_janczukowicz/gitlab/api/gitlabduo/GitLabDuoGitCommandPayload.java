package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoGitCommandPayload(String prompt) {
    public GitLabDuoGitCommandPayload {
        requireNonNull(prompt, "prompt");
    }
}
