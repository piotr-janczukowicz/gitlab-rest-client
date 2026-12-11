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
class GitLabProjectRelationsExportGetStatusVariantsTest {

    @Test
    void of_shouldGiveItems() {
        final GitLabProjectRelationsExportGetStatusVariants value = GitLabProjectRelationsExportGetStatusVariants.of(
                List.of(CommonCatalogFixtures.bulkImportsExportStatus()));

        assertThat(value)
                .isEqualTo(new GitLabProjectRelationsExportGetStatusVariants.Items(
                        List.of(CommonCatalogFixtures.bulkImportsExportStatus())));
    }

    @Test
    void constructor_shouldRefuseNull_whenItemsItemsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectRelationsExportGetStatusVariants.Items(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuse_whenAItemsItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectRelationsExportGetStatusVariants.Items(
                Arrays.asList(CommonCatalogFixtures.bulkImportsExportStatus(), null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyItems_whenSourceChanges() {
        final List<GitLabBulkImportsExportStatus> source = new ArrayList<>(List.of(
                CommonCatalogFixtures.bulkImportsExportStatus(), CommonCatalogFixtures.bulkImportsExportStatus()));
        final GitLabProjectRelationsExportGetStatusVariants.Items value =
                new GitLabProjectRelationsExportGetStatusVariants.Items(source);

        source.clear();

        assertThat(value.items())
                .isEqualTo(List.of(
                        CommonCatalogFixtures.bulkImportsExportStatus(),
                        CommonCatalogFixtures.bulkImportsExportStatus()));
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabProjectRelationsExportGetStatusVariantsUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectRelationsExportGetStatusVariantsUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabProjectRelationsExportGetStatusVariantsUnknownIsGivenOne() {
        final GitLabProjectRelationsExportGetStatusVariantsUnknown value =
                new GitLabProjectRelationsExportGetStatusVariantsUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabProjectRelationsExportGetStatusVariantsUnknownHoldsAMap() {
        final GitLabProjectRelationsExportGetStatusVariantsUnknown unknown =
                new GitLabProjectRelationsExportGetStatusVariantsUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabProjectRelationsExportGetStatusVariantsUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabProjectRelationsExportGetStatusVariantsUnknownHoldsAList() {
        final GitLabProjectRelationsExportGetStatusVariantsUnknown unknown =
                new GitLabProjectRelationsExportGetStatusVariantsUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabProjectRelationsExportGetStatusVariantsUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabProjectRelationsExportGetStatusVariantsUnknownHoldsAFlag() {
        final GitLabProjectRelationsExportGetStatusVariantsUnknown unknown =
                new GitLabProjectRelationsExportGetStatusVariantsUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabProjectRelationsExportGetStatusVariantsUnknown[type=Boolean]");
    }
}
