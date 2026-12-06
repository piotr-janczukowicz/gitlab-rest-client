package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectImportExportCreateProjectUploadBuilder {

    private String url;
    private GitLabProjectImportExportCreateProjectUploadHttpMethod httpMethod;

    private GitLabProjectImportExportCreateProjectUploadBuilder() {}

    public static GitLabProjectImportExportCreateProjectUploadBuilder builder() {
        return new GitLabProjectImportExportCreateProjectUploadBuilder();
    }

    public static GitLabProjectImportExportCreateProjectUploadBuilder builder(final GitLabProjectImportExportCreateProjectUpload from) {
        return new GitLabProjectImportExportCreateProjectUploadBuilder()
                .url(from.url())
                .httpMethod(from.httpMethod());
    }

    public GitLabProjectImportExportCreateProjectUploadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectImportExportCreateProjectUploadBuilder httpMethod(final GitLabProjectImportExportCreateProjectUploadHttpMethod httpMethod) {
        this.httpMethod = httpMethod;
        return this;
    }

    public GitLabProjectImportExportCreateProjectUpload build() {
        return new GitLabProjectImportExportCreateProjectUpload(url, httpMethod);
    }
}
