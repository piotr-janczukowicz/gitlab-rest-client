package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectImportExportCreateProjectPayloadTest {

    @Test
    void constructor_shouldCopyExcludedRelations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectImportExportCreateProjectPayload value =
                GitLabProjectImportExportCreateProjectPayloadBuilder.builder(
                                ProjectImportExportCatalogFixtures.projectImportExportCreateProjectPayload())
                        .excludedRelations(source)
                        .build();

        source.clear();

        assertThat(value.excludedRelations()).isEqualTo(List.of("item-0"));
    }
}
