package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDataManagementChecksumPayloadTest {

    @Test
    void constructor_shouldCopyIdentifiers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabDataManagementChecksumPayload value = GitLabDataManagementChecksumPayloadBuilder.builder(
                        DataManagementCatalogFixtures.dataManagementChecksumPayload())
                .identifiers(source)
                .build();

        source.clear();

        assertThat(value.identifiers()).isEqualTo(List.of("item-0"));
    }
}
