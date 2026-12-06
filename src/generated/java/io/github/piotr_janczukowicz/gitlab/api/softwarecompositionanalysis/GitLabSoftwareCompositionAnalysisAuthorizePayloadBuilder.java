package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder {

    private Integer filesize;

    private GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder() {}

    public static GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder builder() {
        return new GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder();
    }

    public static GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder builder(final GitLabSoftwareCompositionAnalysisAuthorizePayload from) {
        return new GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder()
                .filesize(from.filesize());
    }

    public GitLabSoftwareCompositionAnalysisAuthorizePayloadBuilder filesize(final Integer filesize) {
        this.filesize = filesize;
        return this;
    }

    public GitLabSoftwareCompositionAnalysisAuthorizePayload build() {
        return new GitLabSoftwareCompositionAnalysisAuthorizePayload(filesize);
    }
}
