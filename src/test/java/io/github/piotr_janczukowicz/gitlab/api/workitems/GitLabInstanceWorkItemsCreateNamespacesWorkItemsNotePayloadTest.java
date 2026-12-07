package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }
}
