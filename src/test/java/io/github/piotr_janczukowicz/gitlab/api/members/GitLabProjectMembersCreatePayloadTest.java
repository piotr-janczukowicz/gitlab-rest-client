package io.github.piotr_janczukowicz.gitlab.api.members;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMembersCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessLevelIsNull() {
        final GitLabProjectMembersCreatePayloadBuilder builder = GitLabProjectMembersCreatePayloadBuilder.builder(
                        MembersCatalogFixtures.projectMembersCreatePayload())
                .accessLevel(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessLevel");
    }

    private static GitLabProjectMembersCreatePayloadBuilder valid() {
        return GitLabProjectMembersCreatePayloadBuilder.builder(MembersCatalogFixtures.projectMembersCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().userId(null).username(null),
                        "exactly one of userId or username is required"),
                Arguments.of(
                        "user id and username are given",
                        valid().userId(GitLabProjectMembersCreateUserId.of(2L)).username("item"),
                        "exactly one of userId or username is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabProjectMembersCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only user id is given",
                        valid().userId(GitLabProjectMembersCreateUserId.of(2L)).username(null)),
                Arguments.of("only username is given", valid().userId(null).username("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectMembersCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
