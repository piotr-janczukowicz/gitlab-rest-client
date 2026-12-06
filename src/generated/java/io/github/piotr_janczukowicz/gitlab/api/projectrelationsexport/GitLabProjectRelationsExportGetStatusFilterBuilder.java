package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRelationsExportGetStatusFilterBuilder {

    private String relation;

    private GitLabProjectRelationsExportGetStatusFilterBuilder() {}

    public static GitLabProjectRelationsExportGetStatusFilterBuilder builder() {
        return new GitLabProjectRelationsExportGetStatusFilterBuilder();
    }

    public static GitLabProjectRelationsExportGetStatusFilterBuilder builder(final GitLabProjectRelationsExportGetStatusFilter from) {
        return new GitLabProjectRelationsExportGetStatusFilterBuilder()
                .relation(from.relation());
    }

    public GitLabProjectRelationsExportGetStatusFilterBuilder relation(final String relation) {
        this.relation = relation;
        return this;
    }

    public GitLabProjectRelationsExportGetStatusFilter build() {
        return new GitLabProjectRelationsExportGetStatusFilter(relation);
    }
}
