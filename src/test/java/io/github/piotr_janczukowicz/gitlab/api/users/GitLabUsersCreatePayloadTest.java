package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUsersCreatePayloadTest {

    private static GitLabUsersCreatePayloadBuilder valid() {
        return GitLabUsersCreatePayloadBuilder.builder(UsersCatalogFixtures.usersCreatePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("email", valid().email(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("username", valid().username(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabUsersCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenJobTitleIsTooLong() {
        final GitLabUsersCreatePayloadBuilder builder = GitLabUsersCreatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreatePayload())
                .jobTitle("x".repeat(201));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenJobTitleHasTheMaximumLength() {
        final GitLabUsersCreatePayloadBuilder builder = GitLabUsersCreatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreatePayload())
                .jobTitle("x".repeat(200));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabUsersCreatePayloadBuilder builder = GitLabUsersCreatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreatePayload())
                .password(null)
                .resetPassword(null)
                .forceRandomPassword(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of password, resetPassword or forceRandomPassword is required");
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only password is given",
                        valid().password("item").resetPassword(null).forceRandomPassword(null)),
                Arguments.of(
                        "only reset password is given",
                        valid().password(null).resetPassword(true).forceRandomPassword(null)),
                Arguments.of(
                        "only force random password is given",
                        valid().password(null).resetPassword(null).forceRandomPassword(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabUsersCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabUsersCreatePayload value = GitLabUsersCreatePayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreatePayload())
                .resetPassword(null)
                .forceRandomPassword(null)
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
