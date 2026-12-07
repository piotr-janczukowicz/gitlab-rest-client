package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenVerificationStatusIsNull() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder builder =
                GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder.builder(
                                WorkItemsCatalogFixtures
                                        .instanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus())
                        .verificationStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("verificationStatus");
    }
}
