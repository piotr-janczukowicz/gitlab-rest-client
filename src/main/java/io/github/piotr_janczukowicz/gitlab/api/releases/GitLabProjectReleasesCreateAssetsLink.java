package io.github.piotr_janczukowicz.gitlab.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesCreateAssetsLink(
        String name,
        String url,
        @Nullable String directAssetPath,
        @Deprecated @Nullable String filepath,
        @Nullable GitLabReleaseLinkType linkType) {
    public GitLabProjectReleasesCreateAssetsLink {
        requireNonNull(name, "name");
        requireNonNull(url, "url");
    }
}
