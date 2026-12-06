package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDependencyListExportsCreatePayloadBuilder {

    private Boolean sendEmail;
    private GitLabDependencyListExportsCreateExportType exportType;
    private Boolean separateComponentGroupAndName;

    private GitLabDependencyListExportsCreatePayloadBuilder() {}

    public static GitLabDependencyListExportsCreatePayloadBuilder builder() {
        return new GitLabDependencyListExportsCreatePayloadBuilder();
    }

    public static GitLabDependencyListExportsCreatePayloadBuilder builder(final GitLabDependencyListExportsCreatePayload from) {
        return new GitLabDependencyListExportsCreatePayloadBuilder()
                .sendEmail(from.sendEmail())
                .exportType(from.exportType())
                .separateComponentGroupAndName(from.separateComponentGroupAndName());
    }

    public GitLabDependencyListExportsCreatePayloadBuilder sendEmail(final Boolean sendEmail) {
        this.sendEmail = sendEmail;
        return this;
    }

    public GitLabDependencyListExportsCreatePayloadBuilder exportType(final GitLabDependencyListExportsCreateExportType exportType) {
        this.exportType = exportType;
        return this;
    }

    public GitLabDependencyListExportsCreatePayloadBuilder separateComponentGroupAndName(final Boolean separateComponentGroupAndName) {
        this.separateComponentGroupAndName = separateComponentGroupAndName;
        return this;
    }

    public GitLabDependencyListExportsCreatePayload build() {
        return new GitLabDependencyListExportsCreatePayload(sendEmail, exportType, separateComponentGroupAndName);
    }
}
