package io.github.piotr_janczukowicz.gitlab.api.groupimportandexport;

public final class GroupImportAndExportCatalogFixtures {

    private GroupImportAndExportCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupImportAndExportCreateExportRelationPayload
            groupImportAndExportCreateExportRelationPayload() {
        return GitLabGroupImportAndExportCreateExportRelationPayloadBuilder.builder()
                .batched(true)
                .build();
    }

    public static GitLabGroupImportAndExportGetExportRelationsDownloadFilter
            groupImportAndExportGetExportRelationsDownloadFilter() {
        return GitLabGroupImportAndExportGetExportRelationsDownloadFilterBuilder.builder()
                .relation("relation")
                .batched(true)
                .batchNumber(1)
                .build();
    }

    public static GitLabGroupImportAndExportGetExportRelationsStatusFilter
            groupImportAndExportGetExportRelationsStatusFilter() {
        return GitLabGroupImportAndExportGetExportRelationsStatusFilterBuilder.builder()
                .relation("relation")
                .build();
    }
}
