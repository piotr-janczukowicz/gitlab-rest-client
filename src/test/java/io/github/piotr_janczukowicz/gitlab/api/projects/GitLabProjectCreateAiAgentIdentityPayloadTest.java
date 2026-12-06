package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateAiAgentIdentityPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAgentTypeIsNull() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .agentType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("agentType");
    }

    @Test
    void constructor_shouldRefuseNull_whenMachineFingerprintIsNull() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .machineFingerprint(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("machineFingerprint");
    }

    @Test
    void constructor_shouldRefuse_whenMachineFingerprintIsTooShort() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .machineFingerprint("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMachineFingerprintHasTheMinimumLength() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .machineFingerprint("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMachineFingerprintIsTooLong() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .machineFingerprint("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMachineFingerprintHasTheMaximumLength() {
        final GitLabProjectCreateAiAgentIdentityPayloadBuilder builder =
                GitLabProjectCreateAiAgentIdentityPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateAiAgentIdentityPayload())
                        .machineFingerprint("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
