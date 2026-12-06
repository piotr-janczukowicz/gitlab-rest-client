package io.github.piotr_janczukowicz.gitlab.api.projectbadges;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectBadgesGetRenderFilter(String linkUrl, String imageUrl) {
    public GitLabProjectBadgesGetRenderFilter {
        requireNotBlank(linkUrl, "linkUrl");
        requireNotBlank(imageUrl, "imageUrl");
    }

    public static GitLabProjectBadgesGetRenderFilter of(final String linkUrl, final String imageUrl) {
        return GitLabProjectBadgesGetRenderFilterBuilder.builder()
                .linkUrl(linkUrl)
                .imageUrl(imageUrl)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("link_url", linkUrl)
                .text("image_url", imageUrl)
                .build();
    }
}
