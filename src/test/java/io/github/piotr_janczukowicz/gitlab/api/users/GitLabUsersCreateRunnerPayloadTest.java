package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRunnerType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUsersCreateRunnerPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerTypeIsNull() {
        final GitLabUsersCreateRunnerPayloadBuilder builder = GitLabUsersCreateRunnerPayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreateRunnerPayload())
                .runnerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerType");
    }

    @Test
    void constructor_shouldCopyTagList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabUsersCreateRunnerPayload value = GitLabUsersCreateRunnerPayloadBuilder.builder(
                        UsersCatalogFixtures.usersCreateRunnerPayload())
                .tagList(source)
                .build();

        source.clear();

        assertThat(value.tagList()).isEqualTo(List.of("item-0"));
    }

    private static GitLabUsersCreateRunnerPayloadBuilder valid() {
        return GitLabUsersCreateRunnerPayloadBuilder.builder(UsersCatalogFixtures.usersCreateRunnerPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "group id is missing and runner type is group type",
                        valid().runnerType(GitLabRunnerType.GROUP_TYPE).groupId(null),
                        "groupId is required when runnerType is group_type"),
                Arguments.of(
                        "project id is missing and runner type is project type",
                        valid().runnerType(GitLabRunnerType.PROJECT_TYPE).projectId(null),
                        "projectId is required when runnerType is project_type"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabUsersCreateRunnerPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "group id is given and runner type is group type",
                        valid().runnerType(GitLabRunnerType.GROUP_TYPE).groupId(3_000_000_000L)),
                Arguments.of(
                        "group id is missing and runner type is another value",
                        valid().runnerType(GitLabRunnerType.INSTANCE_TYPE).groupId(null)),
                Arguments.of(
                        "project id is given and runner type is project type",
                        valid().runnerType(GitLabRunnerType.PROJECT_TYPE).projectId(3_000_000_000L)),
                Arguments.of(
                        "project id is missing and runner type is another value",
                        valid().runnerType(GitLabRunnerType.INSTANCE_TYPE).projectId(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabUsersCreateRunnerPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
