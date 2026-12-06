package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedPackagesUpdatePayload(
        @Nullable String packageNamePattern,
        @Nullable GitLabProjectProtectedPackagesUpdatePackageType packageType,

        @Nullable OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete> minimumAccessLevelForDelete,

        @Nullable OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush> minimumAccessLevelForPush) {}
