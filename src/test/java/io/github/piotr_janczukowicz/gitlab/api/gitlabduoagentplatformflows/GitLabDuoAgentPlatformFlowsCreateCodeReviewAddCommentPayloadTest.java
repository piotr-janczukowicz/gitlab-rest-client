package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload())
                        .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void constructor_shouldRefuseNull_whenReviewOutputIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateCodeReviewAddCommentPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateCodeReviewAddCommentPayload())
                        .reviewOutput(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reviewOutput");
    }
}
