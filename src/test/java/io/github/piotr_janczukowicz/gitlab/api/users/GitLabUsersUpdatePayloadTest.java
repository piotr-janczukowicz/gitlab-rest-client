package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUsersUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenJobTitleIsTooLong() {
        final GitLabUsersUpdatePayloadBuilder builder = GitLabUsersUpdatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePayload())
                .jobTitle("x".repeat(201));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenJobTitleHasTheMaximumLength() {
        final GitLabUsersUpdatePayloadBuilder builder = GitLabUsersUpdatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePayload())
                .jobTitle("x".repeat(200));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabUsersUpdatePayload value = GitLabUsersUpdatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePayload())
                .password("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
