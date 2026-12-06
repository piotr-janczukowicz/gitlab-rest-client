package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsersCreateEmailPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitLabUsersCreateEmailPayloadBuilder builder = GitLabUsersCreateEmailPayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreateEmailPayload())
                .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }
}
