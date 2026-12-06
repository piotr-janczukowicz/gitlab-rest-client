package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanFilesListBuilder {

    private Map<String, Object> files;

    private GitLabPackageConanFilesListBuilder() {}

    public static GitLabPackageConanFilesListBuilder builder() {
        return new GitLabPackageConanFilesListBuilder();
    }

    public static GitLabPackageConanFilesListBuilder builder(final GitLabPackageConanFilesList from) {
        return new GitLabPackageConanFilesListBuilder()
                .files(from.files());
    }

    public GitLabPackageConanFilesListBuilder files(final Map<String, Object> files) {
        this.files = files;
        return this;
    }

    public GitLabPackageConanFilesList build() {
        return new GitLabPackageConanFilesList(files);
    }
}
