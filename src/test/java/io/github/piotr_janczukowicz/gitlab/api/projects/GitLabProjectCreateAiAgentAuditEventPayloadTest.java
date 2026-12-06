package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateAiAgentAuditEventPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventsIsNull() {
        final GitLabProjectCreateAiAgentAuditEventPayloadBuilder builder =
                GitLabProjectCreateAiAgentAuditEventPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload())
                        .events(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("events");
    }

    @Test
    void constructor_shouldRefuse_whenEventsHasTooManyItems() {
        final GitLabProjectCreateAiAgentAuditEventPayloadBuilder builder =
                GitLabProjectCreateAiAgentAuditEventPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload())
                        .events(Collections.nCopies(501, ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyEvents_whenSourceChanges() {
        final List<GitLabProjectCreateAiAgentAuditEvent> source =
                new ArrayList<>(List.of(ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent()));
        final GitLabProjectCreateAiAgentAuditEventPayload value =
                GitLabProjectCreateAiAgentAuditEventPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentAuditEventPayload())
                        .events(source)
                        .build();

        source.clear();

        assertThat(value.events()).isEqualTo(List.of(ProjectsCatalogFixtures.projectCreateAiAgentAuditEvent()));
    }
}
