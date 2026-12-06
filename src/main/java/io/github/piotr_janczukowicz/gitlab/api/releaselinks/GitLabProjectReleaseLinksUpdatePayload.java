package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleaseLinksUpdatePayload(
        @Nullable String name,
        @Nullable String url,
        @Nullable String directAssetPath,
        @Deprecated @Nullable String filepath,
        @Nullable GitLabReleaseLinkType linkType) {
    public GitLabProjectReleaseLinksUpdatePayload {
        if (name == null && url == null) {
            throw new IllegalArgumentException("at least one of name or url is required");
        }
    }
}
