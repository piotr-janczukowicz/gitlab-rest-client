package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceFeatureFlagsCreatePayload(
        GitLabInstanceFeatureFlagsCreateValue value,
        @Nullable GitLabInstanceFeatureFlagsCreateKey key,
        @Nullable String featureGroup,
        @Nullable String user,
        @Nullable String group,
        @Nullable String namespace,
        @Nullable String project,
        @Nullable String organization,
        @Nullable String repository,
        @Nullable String runner,
        @Nullable String endpoint,
        @Nullable Boolean force) {
    public GitLabInstanceFeatureFlagsCreatePayload {
        requireNonNull(value, "value");
        if (key != null && featureGroup != null) {
            throw new IllegalArgumentException("key and featureGroup must not both be given");
        }
        if (key != null && user != null) {
            throw new IllegalArgumentException("key and user must not both be given");
        }
        if (key != null && group != null) {
            throw new IllegalArgumentException("key and group must not both be given");
        }
        if (key != null && namespace != null) {
            throw new IllegalArgumentException("key and namespace must not both be given");
        }
        if (key != null && project != null) {
            throw new IllegalArgumentException("key and project must not both be given");
        }
        if (key != null && organization != null) {
            throw new IllegalArgumentException("key and organization must not both be given");
        }
        if (key != null && repository != null) {
            throw new IllegalArgumentException("key and repository must not both be given");
        }
        if (key != null && runner != null) {
            throw new IllegalArgumentException("key and runner must not both be given");
        }
        if (key != null && endpoint != null) {
            throw new IllegalArgumentException("key and endpoint must not both be given");
        }
    }
}
