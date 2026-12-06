package io.github.piotr_janczukowicz.gitlab.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectReleasesCreateAssets(@Nullable List<GitLabProjectReleasesCreateAssetsLink> links) {
    public GitLabProjectReleasesCreateAssets {
        links = ListUtils.copy(links);
    }
}
