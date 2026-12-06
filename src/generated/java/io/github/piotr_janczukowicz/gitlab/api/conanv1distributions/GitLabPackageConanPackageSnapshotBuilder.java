package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanPackageSnapshotBuilder {

    private Map<String, Object> packageSnapshot;

    private GitLabPackageConanPackageSnapshotBuilder() {}

    public static GitLabPackageConanPackageSnapshotBuilder builder() {
        return new GitLabPackageConanPackageSnapshotBuilder();
    }

    public static GitLabPackageConanPackageSnapshotBuilder builder(final GitLabPackageConanPackageSnapshot from) {
        return new GitLabPackageConanPackageSnapshotBuilder()
                .packageSnapshot(from.packageSnapshot());
    }

    public GitLabPackageConanPackageSnapshotBuilder packageSnapshot(final Map<String, Object> packageSnapshot) {
        this.packageSnapshot = packageSnapshot;
        return this;
    }

    public GitLabPackageConanPackageSnapshot build() {
        return new GitLabPackageConanPackageSnapshot(packageSnapshot);
    }
}
