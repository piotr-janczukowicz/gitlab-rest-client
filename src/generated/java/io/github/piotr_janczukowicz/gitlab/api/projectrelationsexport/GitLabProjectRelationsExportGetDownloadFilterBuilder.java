package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRelationsExportGetDownloadFilterBuilder {

    private String relation;
    private Boolean batched;
    private Integer batchNumber;

    private GitLabProjectRelationsExportGetDownloadFilterBuilder() {}

    public static GitLabProjectRelationsExportGetDownloadFilterBuilder builder() {
        return new GitLabProjectRelationsExportGetDownloadFilterBuilder();
    }

    public static GitLabProjectRelationsExportGetDownloadFilterBuilder builder(final GitLabProjectRelationsExportGetDownloadFilter from) {
        return new GitLabProjectRelationsExportGetDownloadFilterBuilder()
                .relation(from.relation())
                .batched(from.batched())
                .batchNumber(from.batchNumber());
    }

    public GitLabProjectRelationsExportGetDownloadFilterBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabProjectRelationsExportGetDownloadFilterBuilder batched(final Boolean batched) {
        this.batched = batched;
        return this;
    }

    public GitLabProjectRelationsExportGetDownloadFilterBuilder batchNumber(final Integer batchNumber) {
        this.batchNumber = batchNumber;
        return this;
    }

    public GitLabProjectRelationsExportGetDownloadFilter build() {
        return new GitLabProjectRelationsExportGetDownloadFilter(relation, batched, batchNumber);
    }
}
