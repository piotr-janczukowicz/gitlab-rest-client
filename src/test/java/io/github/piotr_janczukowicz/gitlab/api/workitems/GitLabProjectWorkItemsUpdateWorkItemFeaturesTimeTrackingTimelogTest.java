package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogTest {

    @Test
    void constructor_shouldRefuseNull_whenTimeSpentIsNull() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder builder =
                GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder.builder(
                                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog())
                        .timeSpent(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("timeSpent");
    }
}
