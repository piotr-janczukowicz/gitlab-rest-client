package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsAddSpentTimePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDurationIsNull() {
        final GitLabProjectMergeRequestsAddSpentTimePayloadBuilder builder =
                GitLabProjectMergeRequestsAddSpentTimePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsAddSpentTimePayload())
                        .duration(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("duration");
    }
}
