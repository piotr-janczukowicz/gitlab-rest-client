package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoGitCommandPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPromptIsNull() {
        final GitLabDuoGitCommandPayloadBuilder builder = GitLabDuoGitCommandPayloadBuilder.builder(
                        DuoCatalogFixtures.duoGitCommandPayload())
                .prompt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("prompt");
    }
}
