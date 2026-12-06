package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsersUpdateStatusPayloadTest {

    @Test
    void constructor_shouldRefuse_whenMessageIsTooLong() {
        final GitLabUsersUpdateStatusPayloadBuilder builder = GitLabUsersUpdateStatusPayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdateStatusPayload())
                .message("x".repeat(101));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMessageHasTheMaximumLength() {
        final GitLabUsersUpdateStatusPayloadBuilder builder = GitLabUsersUpdateStatusPayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdateStatusPayload())
                .message("x".repeat(100));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
