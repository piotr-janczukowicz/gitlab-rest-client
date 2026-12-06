package io.github.piotr_janczukowicz.gitlab.api.keys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabKeysCreateUsersKeyPayload(
        String key,
        String title,
        @Nullable Instant expiresAt,
        @Nullable GitLabKeysCreateUsersKeyUsageType usageType) {
    public GitLabKeysCreateUsersKeyPayload {
        requireNonNull(key, "key");
        requireNonNull(title, "title");
    }
}
