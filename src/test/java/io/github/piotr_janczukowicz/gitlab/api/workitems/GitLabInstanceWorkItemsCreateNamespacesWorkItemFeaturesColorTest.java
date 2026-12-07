package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorTest {

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder builder =
                GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder.builder(
                                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesColor())
                        .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }
}
