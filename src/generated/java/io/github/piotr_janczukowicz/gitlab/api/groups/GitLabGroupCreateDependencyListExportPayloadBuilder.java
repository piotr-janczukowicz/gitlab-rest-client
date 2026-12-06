package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCreateDependencyListExportPayloadBuilder {

    private Boolean sendEmail;
    private GitLabGroupCreateDependencyListExportType exportType;

    private GitLabGroupCreateDependencyListExportPayloadBuilder() {}

    public static GitLabGroupCreateDependencyListExportPayloadBuilder builder() {
        return new GitLabGroupCreateDependencyListExportPayloadBuilder();
    }

    public static GitLabGroupCreateDependencyListExportPayloadBuilder builder(final GitLabGroupCreateDependencyListExportPayload from) {
        return new GitLabGroupCreateDependencyListExportPayloadBuilder()
                .sendEmail(from.sendEmail())
                .exportType(from.exportType());
    }

    public GitLabGroupCreateDependencyListExportPayloadBuilder sendEmail(final Boolean sendEmail) {
        this.sendEmail = sendEmail;
        return this;
    }

    public GitLabGroupCreateDependencyListExportPayloadBuilder exportType(final GitLabGroupCreateDependencyListExportType exportType) {
        this.exportType = exportType;
        return this;
    }

    public GitLabGroupCreateDependencyListExportPayload build() {
        return new GitLabGroupCreateDependencyListExportPayload(sendEmail, exportType);
    }
}
