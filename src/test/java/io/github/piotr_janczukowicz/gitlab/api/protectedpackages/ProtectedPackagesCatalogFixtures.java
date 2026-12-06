package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.json.OptionalNull;

public final class ProtectedPackagesCatalogFixtures {

    private ProtectedPackagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectPackagesProtectionRule projectPackagesProtectionRule() {
        return GitLabProjectPackagesProtectionRuleBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .packageNamePattern("flightjs/flight")
                .packageType("npm")
                .minimumAccessLevelForDelete("owner")
                .minimumAccessLevelForPush("maintainer")
                .build();
    }

    public static GitLabProjectProtectedPackagesCreatePayload projectProtectedPackagesCreatePayload() {
        return GitLabProjectProtectedPackagesCreatePayloadBuilder.builder()
                .packageNamePattern("package_name_pattern")
                .packageType(GitLabProjectProtectedPackagesCreatePackageType.CARGO)
                .minimumAccessLevelForDelete(GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete.OWNER)
                .build();
    }

    public static GitLabProjectProtectedPackagesUpdatePayload projectProtectedPackagesUpdatePayload() {
        return GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder()
                .packageNamePattern("package_name_pattern")
                .packageType(GitLabProjectProtectedPackagesUpdatePackageType.CARGO)
                .minimumAccessLevelForDelete(
                        OptionalNull.of(GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete.OWNER))
                .minimumAccessLevelForPush(
                        OptionalNull.of(GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush.MAINTAINER))
                .build();
    }
}
