package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitLabProjectProtectedPackagesUpdatePayloadBuilder {

    private String packageNamePattern;
    private GitLabProjectProtectedPackagesUpdatePackageType packageType;
    private OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete> minimumAccessLevelForDelete;
    private OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush> minimumAccessLevelForPush;

    private GitLabProjectProtectedPackagesUpdatePayloadBuilder() {}

    public static GitLabProjectProtectedPackagesUpdatePayloadBuilder builder() {
        return new GitLabProjectProtectedPackagesUpdatePayloadBuilder();
    }

    public static GitLabProjectProtectedPackagesUpdatePayloadBuilder builder(final GitLabProjectProtectedPackagesUpdatePayload from) {
        return new GitLabProjectProtectedPackagesUpdatePayloadBuilder()
                .packageNamePattern(from.packageNamePattern())
                .packageType(from.packageType())
                .minimumAccessLevelForDelete(from.minimumAccessLevelForDelete())
                .minimumAccessLevelForPush(from.minimumAccessLevelForPush());
    }

    public GitLabProjectProtectedPackagesUpdatePayloadBuilder packageNamePattern(final String packageNamePattern) {
        this.packageNamePattern = packageNamePattern;
        return this;
    }

    public GitLabProjectProtectedPackagesUpdatePayloadBuilder packageType(final GitLabProjectProtectedPackagesUpdatePackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitLabProjectProtectedPackagesUpdatePayloadBuilder minimumAccessLevelForDelete(final OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete> minimumAccessLevelForDelete) {
        this.minimumAccessLevelForDelete = minimumAccessLevelForDelete;
        return this;
    }

    public GitLabProjectProtectedPackagesUpdatePayloadBuilder minimumAccessLevelForPush(final OptionalNull<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush> minimumAccessLevelForPush) {
        this.minimumAccessLevelForPush = minimumAccessLevelForPush;
        return this;
    }

    public GitLabProjectProtectedPackagesUpdatePayload build() {
        return new GitLabProjectProtectedPackagesUpdatePayload(packageNamePattern, packageType, minimumAccessLevelForDelete, minimumAccessLevelForPush);
    }
}
