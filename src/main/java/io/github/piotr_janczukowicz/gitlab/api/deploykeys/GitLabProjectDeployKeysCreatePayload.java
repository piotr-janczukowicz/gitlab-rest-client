package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeployKeysCreatePayload(
        String key,
        String title,
        @Nullable Boolean canPush,
        @Nullable Instant expiresAt) {
    public GitLabProjectDeployKeysCreatePayload {
        requireNonNull(key, "key");
        requireNonNull(title, "title");
    }
}
