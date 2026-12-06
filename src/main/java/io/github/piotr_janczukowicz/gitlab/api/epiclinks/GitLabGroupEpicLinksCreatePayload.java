package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicLinksCreatePayload(
        String title, @Nullable Boolean confidential) {
    public GitLabGroupEpicLinksCreatePayload {
        requireNonNull(title, "title");
    }
}
