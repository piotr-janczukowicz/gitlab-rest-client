package io.github.piotr_janczukowicz.gitlab.api.draftnotes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDraftNotesBulkPublishPayloadTest {

    @Test
    void constructor_shouldCopyIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectDraftNotesBulkPublishPayload value =
                GitLabProjectDraftNotesBulkPublishPayloadBuilder.builder(
                                DraftNotesCatalogFixtures.projectDraftNotesBulkPublishPayload())
                        .ids(source)
                        .build();

        source.clear();

        assertThat(value.ids()).isEqualTo(List.of(1L));
    }
}
