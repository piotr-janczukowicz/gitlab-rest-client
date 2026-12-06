package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeployKeysUpdatePayload(
        @Nullable String title, @Nullable Boolean canPush) {
    public GitLabProjectDeployKeysUpdatePayload {
        if (title == null && canPush == null) {
            throw new IllegalArgumentException("at least one of title or canPush is required");
        }
    }
}
