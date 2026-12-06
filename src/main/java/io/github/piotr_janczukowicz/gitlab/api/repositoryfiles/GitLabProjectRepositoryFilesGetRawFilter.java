package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesGetRawFilter(
        @Nullable String ref, @Nullable Boolean lfs) {
    public GitLabProjectRepositoryFilesGetRawFilter {
        requireMinLength(ref, 1, "ref");
    }

    public static GitLabProjectRepositoryFilesGetRawFilter empty() {
        return GitLabProjectRepositoryFilesGetRawFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("ref", ref).value("lfs", lfs).build();
    }
}
