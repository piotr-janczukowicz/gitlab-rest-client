package io.github.piotr_janczukowicz.gitlab.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupImportAndExportGetExportRelationsStatusVariantsTest {

    @Test
    void of_shouldGiveItems() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariants value =
                GitLabGroupImportAndExportGetExportRelationsStatusVariants.of(
                        List.of(CommonCatalogFixtures.bulkImportsExportStatus()));

        assertThat(value)
                .isEqualTo(new GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items(
                        List.of(CommonCatalogFixtures.bulkImportsExportStatus())));
    }

    @Test
    void constructor_shouldRefuseNull_whenItemsItemsIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuse_whenAItemsItemIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items(
                        Arrays.asList(CommonCatalogFixtures.bulkImportsExportStatus(), null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyItems_whenSourceChanges() {
        final List<GitLabBulkImportsExportStatus> source = new ArrayList<>(List.of(
                CommonCatalogFixtures.bulkImportsExportStatus(), CommonCatalogFixtures.bulkImportsExportStatus()));
        final GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items value =
                new GitLabGroupImportAndExportGetExportRelationsStatusVariants.Items(source);

        source.clear();

        assertThat(value.items())
                .isEqualTo(List.of(
                        CommonCatalogFixtures.bulkImportsExportStatus(),
                        CommonCatalogFixtures.bulkImportsExportStatus()));
    }

    @Test
    void
            constructor_shouldRefuseNull_whenGitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknownValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void
            constructor_shouldKeepTheValue_whenGitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknownIsGivenOne() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown value =
                new GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknownHoldsAMap() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown unknown =
                new GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknownHoldsAList() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown unknown =
                new GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown(List.of("secret-value"));

        assertThat(unknown.toString())
                .isEqualTo("GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknownHoldsAFlag() {
        final GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown unknown =
                new GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown(true);

        assertThat(unknown.toString())
                .isEqualTo("GitLabGroupImportAndExportGetExportRelationsStatusVariantsUnknown[type=Boolean]");
    }
}
