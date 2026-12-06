package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DuoCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDuoCreatePayloadIsCopied() {
        final GitLabDuoCreatePayload fixture = DuoCatalogFixtures.duoCreatePayload();

        assertThat(GitLabDuoCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDuoGitCommandPayloadIsCopied() {
        final GitLabDuoGitCommandPayload fixture = DuoCatalogFixtures.duoGitCommandPayload();

        assertThat(GitLabDuoGitCommandPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
