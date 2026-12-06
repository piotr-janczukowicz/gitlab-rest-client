package io.github.piotr_janczukowicz.gitlab.api.usersshandgpgkeys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserSshAndGpgKeysCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabUserSshAndGpgKeysCreatePayloadBuilder builder = GitLabUserSshAndGpgKeysCreatePayloadBuilder.builder(
                        UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabUserSshAndGpgKeysCreatePayloadBuilder builder = GitLabUserSshAndGpgKeysCreatePayloadBuilder.builder(
                        UserSshAndGpgKeysCatalogFixtures.userSshAndGpgKeysCreatePayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
