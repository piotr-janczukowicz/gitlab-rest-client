package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RemoteMirrorsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMirrorHostKeyIsCopied() {
        final GitLabMirrorHostKey fixture = RemoteMirrorsCatalogFixtures.mirrorHostKey();

        assertThat(GitLabMirrorHostKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRemoteMirrorsCreatePayloadIsCopied() {
        final GitLabProjectRemoteMirrorsCreatePayload fixture =
                RemoteMirrorsCatalogFixtures.projectRemoteMirrorsCreatePayload();

        assertThat(GitLabProjectRemoteMirrorsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRemoteMirrorsUpdatePayloadIsCopied() {
        final GitLabProjectRemoteMirrorsUpdatePayload fixture =
                RemoteMirrorsCatalogFixtures.projectRemoteMirrorsUpdatePayload();

        assertThat(GitLabProjectRemoteMirrorsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRemoteMirrorIsCopied() {
        final GitLabRemoteMirror fixture = RemoteMirrorsCatalogFixtures.remoteMirror();

        assertThat(GitLabRemoteMirrorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
