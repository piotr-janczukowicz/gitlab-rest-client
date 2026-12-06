package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

public final class ProjectRelationsExportCatalogFixtures {

    private ProjectRelationsExportCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectRelationsExportCreatePayload projectRelationsExportCreatePayload() {
        return GitLabProjectRelationsExportCreatePayloadBuilder.builder()
                .batched(true)
                .build();
    }

    public static GitLabProjectRelationsExportGetDownloadFilter projectRelationsExportGetDownloadFilter() {
        return GitLabProjectRelationsExportGetDownloadFilterBuilder.builder()
                .relation("relation")
                .batched(true)
                .batchNumber(1)
                .build();
    }

    public static GitLabProjectRelationsExportGetStatusFilter projectRelationsExportGetStatusFilter() {
        return GitLabProjectRelationsExportGetStatusFilterBuilder.builder()
                .relation("relation")
                .build();
    }
}
