package io.github.piotr_janczukowicz.gitlab.api.keys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabKeysCreateUserGpgKeyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabKeysCreateUserGpgKeyPayloadBuilder builder = GitLabKeysCreateUserGpgKeyPayloadBuilder.builder(
                        KeysCatalogFixtures.keysCreateUserGpgKeyPayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
