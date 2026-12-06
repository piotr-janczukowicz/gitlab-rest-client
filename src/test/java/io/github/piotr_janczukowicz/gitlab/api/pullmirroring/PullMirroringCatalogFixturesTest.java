package io.github.piotr_janczukowicz.gitlab.api.pullmirroring;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PullMirroringCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectPullMirroringCreatePayloadIsCopied() {
        final GitLabProjectPullMirroringCreatePayload fixture =
                PullMirroringCatalogFixtures.projectPullMirroringCreatePayload();

        assertThat(GitLabProjectPullMirroringCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPullMirroringUpdatePayloadIsCopied() {
        final GitLabProjectPullMirroringUpdatePayload fixture =
                PullMirroringCatalogFixtures.projectPullMirroringUpdatePayload();

        assertThat(GitLabProjectPullMirroringUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPullMirrorIsCopied() {
        final GitLabPullMirror fixture = PullMirroringCatalogFixtures.pullMirror();

        assertThat(GitLabPullMirrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
