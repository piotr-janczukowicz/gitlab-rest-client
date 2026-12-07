package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemsNotePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
