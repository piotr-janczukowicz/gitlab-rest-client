package io.github.piotr_janczukowicz.gitlab.test;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupImportAndExportGetExportRelationsStatusVariants;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectRelationsExportGetStatusVariants;
import java.util.List;

public final class GitLabApiSamples {

    private GitLabApiSamples() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupImportAndExportGetExportRelationsStatusVariants
            gitLabGroupImportAndExportGetExportRelationsStatusVariants() {
        return GitLabGroupImportAndExportGetExportRelationsStatusVariants.of(
                List.of(CommonCatalogFixtures.bulkImportsExportStatus()));
    }

    public static GitLabProjectRelationsExportGetStatusVariants gitLabProjectRelationsExportGetStatusVariants() {
        return GitLabProjectRelationsExportGetStatusVariants.of(
                List.of(CommonCatalogFixtures.bulkImportsExportStatus()));
    }
}
