package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateAiAgentSessionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAgentTypeIsNull() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .agentType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("agentType");
    }

    @Test
    void constructor_shouldRefuseNull_whenSyncTypeIsNull() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .syncType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("syncType");
    }

    @Test
    void constructor_shouldRefuse_whenGoalIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .goal("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGoalHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .goal("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenIdempotencyKeyIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .idempotencyKey("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdempotencyKeyHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .idempotencyKey("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenIdempotencyKeyIsTooLong() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .idempotencyKey("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdempotencyKeyHasTheMaximumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .idempotencyKey("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenWorkflowDefinitionIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .workflowDefinition("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenWorkflowDefinitionHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .workflowDefinition("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGlabVersionIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .glabVersion("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGlabVersionHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .glabVersion("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenGlabVersionIsTooLong() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .glabVersion("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGlabVersionHasTheMaximumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .glabVersion("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAgentVersionIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .agentVersion("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAgentVersionHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .agentVersion("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAgentVersionIsTooLong() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .agentVersion("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenAgentVersionHasTheMaximumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .agentVersion("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenParentIdempotencyKeyIsTooShort() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .parentIdempotencyKey("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenParentIdempotencyKeyHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .parentIdempotencyKey("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenParentIdempotencyKeyIsTooLong() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .parentIdempotencyKey("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenParentIdempotencyKeyHasTheMaximumLength() {
        final GitLabProjectCreateAiAgentSessionPayloadBuilder builder =
                GitLabProjectCreateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentSessionPayload())
                        .parentIdempotencyKey("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
