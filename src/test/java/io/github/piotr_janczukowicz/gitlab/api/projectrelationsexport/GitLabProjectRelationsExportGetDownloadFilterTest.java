package io.github.piotr_janczukowicz.gitlab.api.projectrelationsexport;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRelationsExportGetDownloadFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRelationIsNull() {
        final GitLabProjectRelationsExportGetDownloadFilterBuilder builder =
                GitLabProjectRelationsExportGetDownloadFilterBuilder.builder(
                                GitLabProjectRelationsExportGetDownloadFilterBuilder.builder()
                                        .relation("relation")
                                        .batched(true)
                                        .batchNumber(1)
                                        .build())
                        .relation(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("relation");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRelationIsBlank() {
        final GitLabProjectRelationsExportGetDownloadFilterBuilder builder =
                GitLabProjectRelationsExportGetDownloadFilterBuilder.builder(
                                GitLabProjectRelationsExportGetDownloadFilterBuilder.builder()
                                        .relation("relation")
                                        .batched(true)
                                        .batchNumber(1)
                                        .build())
                        .relation(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("relation");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRelationsExportGetDownloadFilter filter =
                GitLabProjectRelationsExportGetDownloadFilterBuilder.builder()
                        .relation("relation")
                        .batched(true)
                        .batchNumber(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("relation", "relation"),
                        Map.entry("batched", "true"),
                        Map.entry("batch_number", "1"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRelationsExportGetDownloadFilter filter =
                GitLabProjectRelationsExportGetDownloadFilter.of("relation");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("relation", "relation"));
    }
}
