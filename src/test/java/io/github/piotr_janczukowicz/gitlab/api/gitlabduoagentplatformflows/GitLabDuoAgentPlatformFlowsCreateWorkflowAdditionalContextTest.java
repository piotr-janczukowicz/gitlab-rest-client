package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextTest {

    @Test
    void constructor_shouldRefuseNull_whenCategoryIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateWorkflowAdditionalContext())
                        .category(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("category");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowAdditionalContextBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateWorkflowAdditionalContext())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
