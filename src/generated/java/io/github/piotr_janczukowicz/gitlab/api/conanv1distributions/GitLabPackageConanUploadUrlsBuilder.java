package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabPackageConanUploadUrlsBuilder {

    private Map<String, Object> uploadUrls;

    private GitLabPackageConanUploadUrlsBuilder() {}

    public static GitLabPackageConanUploadUrlsBuilder builder() {
        return new GitLabPackageConanUploadUrlsBuilder();
    }

    public static GitLabPackageConanUploadUrlsBuilder builder(final GitLabPackageConanUploadUrls from) {
        return new GitLabPackageConanUploadUrlsBuilder()
                .uploadUrls(from.uploadUrls());
    }

    public GitLabPackageConanUploadUrlsBuilder uploadUrls(final Map<String, Object> uploadUrls) {
        this.uploadUrls = uploadUrls;
        return this;
    }

    public GitLabPackageConanUploadUrls build() {
        return new GitLabPackageConanUploadUrls(uploadUrls);
    }
}
