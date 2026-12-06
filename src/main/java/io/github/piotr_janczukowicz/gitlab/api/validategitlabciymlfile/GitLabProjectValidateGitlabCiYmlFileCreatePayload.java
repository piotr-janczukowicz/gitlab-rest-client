package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectValidateGitlabCiYmlFileCreatePayload(
        String content,
        @Nullable Boolean dryRun,
        @Nullable Boolean includeJobs,
        @Nullable String ref) {
    public GitLabProjectValidateGitlabCiYmlFileCreatePayload {
        requireNonNull(content, "content");
    }
}
