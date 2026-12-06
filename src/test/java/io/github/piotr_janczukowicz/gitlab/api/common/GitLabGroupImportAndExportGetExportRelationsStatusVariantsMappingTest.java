package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabGroupImportAndExportGetExportRelationsStatusVariantsMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariants decoded = decode(
                "group-import-and-export-get-export-relations-status-variants-as-unknown.json",
                GitLabGroupImportAndExportGetExportRelationsStatusVariants.class);

        assertThat(decoded).isInstanceOf(GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "group-import-and-export-get-export-relations-status-variants-as-unknown.json",
                GitLabGroupImportAndExportGetExportRelationsStatusVariants.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("group-import-and-export-get-export-relations-status-variants-as-unknown.json")
                        + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("group-import-and-export-get-export-relations-status-variants-as-unknown.json"));
    }

    private record ListOf(List<GitLabGroupImportAndExportGetExportRelationsStatusVariants> items) {}
}
