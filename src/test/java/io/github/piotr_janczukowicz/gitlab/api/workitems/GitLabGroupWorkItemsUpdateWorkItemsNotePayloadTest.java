package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsUpdateWorkItemsNotePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsNotePayload())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsNotePayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsNotePayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
