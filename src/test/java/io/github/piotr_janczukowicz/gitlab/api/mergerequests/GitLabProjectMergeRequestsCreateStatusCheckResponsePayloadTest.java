package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder builder =
                GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload())
                        .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder builder =
                GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder.builder(
                                MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
