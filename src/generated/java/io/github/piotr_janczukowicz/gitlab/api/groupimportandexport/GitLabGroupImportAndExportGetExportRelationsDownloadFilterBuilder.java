package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder {

    private String relation;
    private Boolean batched;
    private Integer batchNumber;

    private GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder() {}

    public static GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder builder() {
        return new GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder();
    }

    public static GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder builder(final GitLabGroupImportAndExportGetExportRelationsDownloadFilter from) {
        return new GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder()
                .relation(from.relation())
                .batched(from.batched())
                .batchNumber(from.batchNumber());
    }

    public GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder batched(final Boolean batched) {
        this.batched = batched;
        return this;
    }

    public GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder batchNumber(final Integer batchNumber) {
        this.batchNumber = batchNumber;
        return this;
    }

    public GitLabGroupImportAndExportGetExportRelationsDownloadFilter build() {
        return new GitLabGroupImportAndExportGetExportRelationsDownloadFilter(relation, batched, batchNumber);
    }
}
