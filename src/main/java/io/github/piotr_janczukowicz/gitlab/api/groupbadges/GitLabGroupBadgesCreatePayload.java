package io.github.piotr_janczukowicz.gitlab.api.groupbadges;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupBadgesCreatePayload(
        String linkUrl, String imageUrl, @Nullable String name) {
    public GitLabGroupBadgesCreatePayload {
        requireNonNull(linkUrl, "linkUrl");
        requireNonNull(imageUrl, "imageUrl");
    }
}
