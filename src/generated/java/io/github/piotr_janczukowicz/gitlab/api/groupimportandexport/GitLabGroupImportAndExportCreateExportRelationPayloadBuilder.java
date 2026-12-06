package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupImportAndExportCreateExportRelationPayloadBuilder {

    private Boolean batched;

    private GitLabGroupImportAndExportCreateExportRelationPayloadBuilder() {}

    public static GitLabGroupImportAndExportCreateExportRelationPayloadBuilder builder() {
        return new GitLabGroupImportAndExportCreateExportRelationPayloadBuilder();
    }

    public static GitLabGroupImportAndExportCreateExportRelationPayloadBuilder builder(final GitLabGroupImportAndExportCreateExportRelationPayload from) {
        return new GitLabGroupImportAndExportCreateExportRelationPayloadBuilder()
                .batched(from.batched());
    }

    public GitLabGroupImportAndExportCreateExportRelationPayloadBuilder batched(final Boolean batched) {
        this.batched = batched;
        return this;
    }

    public GitLabGroupImportAndExportCreateExportRelationPayload build() {
        return new GitLabGroupImportAndExportCreateExportRelationPayload(batched);
    }
}
