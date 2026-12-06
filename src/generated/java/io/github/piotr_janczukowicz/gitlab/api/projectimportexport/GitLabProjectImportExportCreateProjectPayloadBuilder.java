package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectImportExportCreateProjectPayloadBuilder {

    private String description;
    private GitLabProjectImportExportCreateProjectUpload upload;
    private List<String> excludedRelations;

    private GitLabProjectImportExportCreateProjectPayloadBuilder() {}

    public static GitLabProjectImportExportCreateProjectPayloadBuilder builder() {
        return new GitLabProjectImportExportCreateProjectPayloadBuilder();
    }

    public static GitLabProjectImportExportCreateProjectPayloadBuilder builder(final GitLabProjectImportExportCreateProjectPayload from) {
        return new GitLabProjectImportExportCreateProjectPayloadBuilder()
                .description(from.description())
                .upload(from.upload())
                .excludedRelations(from.excludedRelations());
    }

    public GitLabProjectImportExportCreateProjectPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectImportExportCreateProjectPayloadBuilder upload(final GitLabProjectImportExportCreateProjectUpload upload) {
        this.upload = upload;
        return this;
    }

    public GitLabProjectImportExportCreateProjectPayloadBuilder excludedRelations(final List<String> excludedRelations) {
        this.excludedRelations = excludedRelations;
        return this;
    }

    public GitLabProjectImportExportCreateProjectPayload build() {
        return new GitLabProjectImportExportCreateProjectPayload(description, upload, excludedRelations);
    }
}
