package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import java.util.List;
import org.junit.jupiter.api.Test;

class GitLabProjectRelationsExportGetStatusVariantsMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldGiveTheUnknownBranch_whenNoBranchTakesTheValue() {
        final GitLabProjectRelationsExportGetStatusVariants decoded = decode(
                "project-relations-export-get-status-variants-as-unknown.json",
                GitLabProjectRelationsExportGetStatusVariants.class);

        assertThat(decoded).isInstanceOf(GitLabProjectRelationsExportGetStatusVariantsUnknown.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheBranchIsUnknown() {
        assertRoundTrips(
                "project-relations-export-get-status-variants-as-unknown.json",
                GitLabProjectRelationsExportGetStatusVariants.class);
    }

    @Test
    void encode_shouldWriteTheSameJson_whenTheUnknownBranchIsAListElement() {
        final ListOf decoded = decodeText(
                "{\"items\":[" + tree("project-relations-export-get-status-variants-as-unknown.json") + "]}",
                ListOf.class);

        assertThat(decoded.items())
                .singleElement()
                .isInstanceOf(GitLabProjectRelationsExportGetStatusVariantsUnknown.class);
        assertThat(treeOf(decoded).get("items").get(0))
                .isEqualTo(tree("project-relations-export-get-status-variants-as-unknown.json"));
    }

    private record ListOf(List<GitLabProjectRelationsExportGetStatusVariants> items) {}
}
