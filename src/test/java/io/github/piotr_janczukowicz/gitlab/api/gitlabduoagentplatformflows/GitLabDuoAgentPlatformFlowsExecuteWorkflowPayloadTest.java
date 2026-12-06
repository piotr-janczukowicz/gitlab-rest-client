package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadTest {

    @Test
    void constructor_shouldRefuse_whenProjectIdIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .projectId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenProjectIdHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .projectId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNamespaceIdIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .namespaceId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNamespaceIdHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .namespaceId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenRootNamespaceIdIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .rootNamespaceId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRootNamespaceIdHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .rootNamespaceId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenClientTypeIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .clientType("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenClientTypeHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .clientType("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenUserSelectedModelIdentifierIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .userSelectedModelIdentifier("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenUserSelectedModelIdentifierHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .userSelectedModelIdentifier("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenUserSelectedEffortIsTooLong() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .userSelectedEffort("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenUserSelectedEffortHasTheMaximumLength() {
        final GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsExecuteWorkflowPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsExecuteWorkflowPayload())
                        .userSelectedEffort("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
