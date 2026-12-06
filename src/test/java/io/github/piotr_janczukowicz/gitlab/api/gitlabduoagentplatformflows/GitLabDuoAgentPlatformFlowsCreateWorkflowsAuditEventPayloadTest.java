package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventsIsNull() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload())
                        .events(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("events");
    }

    @Test
    void constructor_shouldRefuse_whenEventsHasTooManyItems() {
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder builder =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload())
                        .events(Collections.nCopies(
                                501,
                                DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEvent> source = new ArrayList<>(
                List.of(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent()));
        final GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayload value =
                GitLabDuoAgentPlatformFlowsCreateWorkflowsAuditEventPayloadBuilder.builder(
                                DuoAgentPlatformFlowsCatalogFixtures
                                        .duoAgentPlatformFlowsCreateWorkflowsAuditEventPayload())
                        .events(source)
                        .build();

        source.clear();

        assertThat(value.events())
                .isEqualTo(
                        List.of(DuoAgentPlatformFlowsCatalogFixtures.duoAgentPlatformFlowsCreateWorkflowsAuditEvent()));
    }
}
