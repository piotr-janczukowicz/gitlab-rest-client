package io.github.piotr_janczukowicz.gitlab.api.keys;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class KeysCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGpgKeyIsCopied() {
        final GitLabGpgKey fixture = KeysCatalogFixtures.gpgKey();

        assertThat(GitLabGpgKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeysCreateUserGpgKeyPayloadIsCopied() {
        final GitLabKeysCreateUserGpgKeyPayload fixture = KeysCatalogFixtures.keysCreateUserGpgKeyPayload();

        assertThat(GitLabKeysCreateUserGpgKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeysCreateUsersGpgKeyPayloadIsCopied() {
        final GitLabKeysCreateUsersGpgKeyPayload fixture = KeysCatalogFixtures.keysCreateUsersGpgKeyPayload();

        assertThat(GitLabKeysCreateUsersGpgKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeysCreateUsersKeyPayloadIsCopied() {
        final GitLabKeysCreateUsersKeyPayload fixture = KeysCatalogFixtures.keysCreateUsersKeyPayload();

        assertThat(GitLabKeysCreateUsersKeyPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenKeysGetFilterIsCopied() {
        final GitLabKeysGetFilter fixture = KeysCatalogFixtures.keysGetFilter();

        assertThat(GitLabKeysGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshKeyWithUserIsCopied() {
        final GitLabSshKeyWithUser fixture = KeysCatalogFixtures.sshKeyWithUser();

        assertThat(GitLabSshKeyWithUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
