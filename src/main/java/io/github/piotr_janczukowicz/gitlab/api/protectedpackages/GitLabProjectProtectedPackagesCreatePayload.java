package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedPackagesCreatePayload(
        String packageNamePattern,
        GitLabProjectProtectedPackagesCreatePackageType packageType,
        @Nullable GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete,
        @Nullable GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush minimumAccessLevelForPush) {
    public GitLabProjectProtectedPackagesCreatePayload {
        requireNonNull(packageNamePattern, "packageNamePattern");
        requireNonNull(packageType, "packageType");
        if (minimumAccessLevelForDelete == null && minimumAccessLevelForPush == null) {
            throw new IllegalArgumentException(
                    "at least one of minimumAccessLevelForDelete or minimumAccessLevelForPush is required");
        }
    }
}
