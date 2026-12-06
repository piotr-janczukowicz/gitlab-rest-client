package io.github.piotr_janczukowicz.gitlab.api.keys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabKeysCreateUsersKeyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabKeysCreateUsersKeyPayloadBuilder builder = GitLabKeysCreateUsersKeyPayloadBuilder.builder(
                        KeysCatalogFixtures.keysCreateUsersKeyPayload())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabKeysCreateUsersKeyPayloadBuilder builder = GitLabKeysCreateUsersKeyPayloadBuilder.builder(
                        KeysCatalogFixtures.keysCreateUsersKeyPayload())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
