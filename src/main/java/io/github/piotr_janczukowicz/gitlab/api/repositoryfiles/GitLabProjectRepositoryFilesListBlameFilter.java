package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRepositoryFilesListBlameFilter(
        String ref,
        @JsonProperty("range[start]") int rangeStart,
        @JsonProperty("range[end]") int rangeEnd) {
    public GitLabProjectRepositoryFilesListBlameFilter {
        requireNotBlank(ref, "ref");
        requireAtLeast(rangeStart, 1, "rangeStart");
        requireAtLeast(rangeEnd, 1, "rangeEnd");
    }

    public static GitLabProjectRepositoryFilesListBlameFilter of(
            final String ref, final int rangeStart, final int rangeEnd) {
        return GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                .ref(ref)
                .rangeStart(rangeStart)
                .rangeEnd(rangeEnd)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("ref", ref)
                .value("range[start]", rangeStart)
                .value("range[end]", rangeEnd)
                .build();
    }
}
