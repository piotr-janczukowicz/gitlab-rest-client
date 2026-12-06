package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserSshAndGpgKeysCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUserSshAndGpgKeysCreatePayloadIsCopied() {
        final GitLabUserSshAndGpgKeysCreatePayload fixture =
                UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload();

        assertThat(GitLabUserSshAndGpgKeysCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
