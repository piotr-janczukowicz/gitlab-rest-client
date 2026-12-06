package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder {

    private String relation;

    private GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder() {}

    public static GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder builder() {
        return new GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder();
    }

    public static GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder builder(final GitLabGroupImportAndExportGetExportRelationsStatusFilter from) {
        return new GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder()
                .relation(from.relation());
    }

    public GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabGroupImportAndExportGetExportRelationsStatusFilter build() {
        return new GitLabGroupImportAndExportGetExportRelationsStatusFilter(relation);
    }
}
