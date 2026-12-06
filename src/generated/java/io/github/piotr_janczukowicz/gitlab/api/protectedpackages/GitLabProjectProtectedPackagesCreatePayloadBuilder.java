package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedPackagesCreatePayloadBuilder {

    private String packageNamePattern;
    private GitLabProjectProtectedPackagesCreatePackageType packageType;
    private GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete;
    private GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush minimumAccessLevelForPush;

    private GitLabProjectProtectedPackagesCreatePayloadBuilder() {}

    public static GitLabProjectProtectedPackagesCreatePayloadBuilder builder() {
        return new GitLabProjectProtectedPackagesCreatePayloadBuilder();
    }

    public static GitLabProjectProtectedPackagesCreatePayloadBuilder builder(final GitLabProjectProtectedPackagesCreatePayload from) {
        return new GitLabProjectProtectedPackagesCreatePayloadBuilder()
                .packageNamePattern(from.packageNamePattern())
                .packageType(from.packageType())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabProjectProtectedPackagesCreatePayloadBuilder packageNamePattern(final String packageNamePattern) {
        this.packageNamePattern = packageNamePattern;
        return this;
    }

    public GitLabProjectProtectedPackagesCreatePayloadBuilder packageType(final GitLabProjectProtectedPackagesCreatePackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabProjectProtectedPackagesCreatePayloadBuilder minimumAccessLevelForDelete(final GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabProjectProtectedPackagesCreatePayloadBuilder minimumAccessLevelForPush(final GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabProjectProtectedPackagesCreatePayload build() {
        return new GitLabProjectProtectedPackagesCreatePayload(packageNamePattern, packageType, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
