package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateDependencyListExportPayloadBuilder {

    private Boolean sendEmail;
    private GitLabProjectCreateDependencyListExportType exportType;
    private Boolean separateComponentGroupAndName;

    private GitLabProjectCreateDependencyListExportPayloadBuilder() {}

    public static GitLabProjectCreateDependencyListExportPayloadBuilder builder() {
        return new GitLabProjectCreateDependencyListExportPayloadBuilder();
    }

    public static GitLabProjectCreateDependencyListExportPayloadBuilder builder(final GitLabProjectCreateDependencyListExportPayload from) {
        return new GitLabProjectCreateDependencyListExportPayloadBuilder()
                .sendEmail(from.sendEmail())
                .exportType(from.exportType())
                .separateComponentGroupAndName(from.separateComponentGroupAndName());
    }

    public GitLabProjectCreateDependencyListExportPayloadBuilder sendEmail(final Boolean sendEmail) {
        this.sendEmail = sendEmail;
        return this;
    }

    public GitLabProjectCreateDependencyListExportPayloadBuilder exportType(final GitLabProjectCreateDependencyListExportType exportType) {
        this.exportType = exportType;
        return this;
    }

    public GitLabProjectCreateDependencyListExportPayloadBuilder separateComponentGroupAndName(final Boolean separateComponentGroupAndName) {
        this.separateComponentGroupAndName = separateComponentGroupAndName;
        return this;
    }

    public GitLabProjectCreateDependencyListExportPayload build() {
        return new GitLabProjectCreateDependencyListExportPayload(sendEmail, exportType, separateComponentGroupAndName);
    }
}
