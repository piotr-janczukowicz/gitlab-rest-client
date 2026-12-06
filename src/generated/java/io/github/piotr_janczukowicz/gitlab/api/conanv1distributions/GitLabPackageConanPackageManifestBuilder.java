package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanPackageManifestBuilder {

    private Map<String, Object> packageUrls;

    private GitLabPackageConanPackageManifestBuilder() {}

    public static GitLabPackageConanPackageManifestBuilder builder() {
        return new GitLabPackageConanPackageManifestBuilder();
    }

    public static GitLabPackageConanPackageManifestBuilder builder(final GitLabPackageConanPackageManifest from) {
        return new GitLabPackageConanPackageManifestBuilder()
                .packageUrls(from.packageUrls());
    }

    public GitLabPackageConanPackageManifestBuilder packageUrls(final Map<String, Object> packageUrls) {
        this.packageUrls = packageUrls;
        return this;
    }

    public GitLabPackageConanPackageManifest build() {
        return new GitLabPackageConanPackageManifest(packageUrls);
    }
}
