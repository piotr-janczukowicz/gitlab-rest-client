package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupBadgesGetRenderFilter(String linkUrl, String imageUrl) {
    public GitLabGroupBadgesGetRenderFilter {
        requireNotBlank(linkUrl, "linkUrl");
        requireNotBlank(imageUrl, "imageUrl");
    }

    public static GitLabGroupBadgesGetRenderFilter of(final String linkUrl, final String imageUrl) {
        return GitLabGroupBadgesGetRenderFilterBuilder.builder()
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
