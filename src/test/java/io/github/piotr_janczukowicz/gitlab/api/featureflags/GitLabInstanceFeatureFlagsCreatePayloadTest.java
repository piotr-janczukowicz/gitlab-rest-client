package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabInstanceFeatureFlagsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabInstanceFeatureFlagsCreatePayloadBuilder builder =
                GitLabInstanceFeatureFlagsCreatePayloadBuilder.builder(
                                FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    private static GitLabInstanceFeatureFlagsCreatePayloadBuilder valid() {
        return GitLabInstanceFeatureFlagsCreatePayloadBuilder.builder(
                FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "key with feature group",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .featureGroup("item")
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and featureGroup must not both be given"),
                Arguments.of(
                        "key with user",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .user("item")
                                .featureGroup(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and user must not both be given"),
                Arguments.of(
                        "key with group",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .group("item")
                                .featureGroup(null)
                                .user(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and group must not both be given"),
                Arguments.of(
                        "key with namespace",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .namespace("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and namespace must not both be given"),
                Arguments.of(
                        "key with project",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .project("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and project must not both be given"),
                Arguments.of(
                        "key with organization",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .organization("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null),
                        "key and organization must not both be given"),
                Arguments.of(
                        "key with repository",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .repository("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .runner(null)
                                .endpoint(null),
                        "key and repository must not both be given"),
                Arguments.of(
                        "key with runner",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .runner("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .endpoint(null),
                        "key and runner must not both be given"),
                Arguments.of(
                        "key with endpoint",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .endpoint("item")
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null),
                        "key and endpoint must not both be given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitLabInstanceFeatureFlagsCreatePayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "key without feature group",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("feature group without key", valid().key(null).featureGroup("item")),
                Arguments.of(
                        "key without user",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .user(null)
                                .featureGroup(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("user without key", valid().key(null).user("item")),
                Arguments.of(
                        "key without group",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .group(null)
                                .featureGroup(null)
                                .user(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("group without key", valid().key(null).group("item")),
                Arguments.of(
                        "key without namespace",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .namespace(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("namespace without key", valid().key(null).namespace("item")),
                Arguments.of(
                        "key without project",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .project(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("project without key", valid().key(null).project("item")),
                Arguments.of(
                        "key without organization",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .organization(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .repository(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("organization without key", valid().key(null).organization("item")),
                Arguments.of(
                        "key without repository",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .repository(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .runner(null)
                                .endpoint(null)),
                Arguments.of("repository without key", valid().key(null).repository("item")),
                Arguments.of(
                        "key without runner",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .runner(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .endpoint(null)),
                Arguments.of("runner without key", valid().key(null).runner("item")),
                Arguments.of(
                        "key without endpoint",
                        valid().key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                                .endpoint(null)
                                .featureGroup(null)
                                .user(null)
                                .group(null)
                                .namespace(null)
                                .project(null)
                                .organization(null)
                                .repository(null)
                                .runner(null)),
                Arguments.of("endpoint without key", valid().key(null).endpoint("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabInstanceFeatureFlagsCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
