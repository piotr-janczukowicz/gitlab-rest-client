package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectUpdateAiAgentSessionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabProjectUpdateAiAgentSessionPayloadBuilder builder =
                GitLabProjectUpdateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuse_whenJsonlSha256IsTooShort() {
        final GitLabProjectUpdateAiAgentSessionPayloadBuilder builder =
                GitLabProjectUpdateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload())
                        .jsonlSha256("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenJsonlSha256IsTooLong() {
        final GitLabProjectUpdateAiAgentSessionPayloadBuilder builder =
                GitLabProjectUpdateAiAgentSessionPayloadBuilder.builder(
                                ProjectsCatalogFixtures.projectUpdateAiAgentSessionPayload())
                        .jsonlSha256("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
