package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabContainerRegistryRuleCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryPathPatternIsNull() {
        final GitLabContainerRegistryRuleCreatePayloadBuilder builder =
                GitLabContainerRegistryRuleCreatePayloadBuilder.builder(
                                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload())
                        .repositoryPathPattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryPathPattern");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabContainerRegistryRuleCreatePayloadBuilder builder =
                GitLabContainerRegistryRuleCreatePayloadBuilder.builder(
                                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload())
                        .minimumAccessLevelForPush(null)
                        .minimumAccessLevelForDelete(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of minimumAccessLevelForPush or minimumAccessLevelForDelete is required");
    }

    private static GitLabContainerRegistryRuleCreatePayloadBuilder valid() {
        return GitLabContainerRegistryRuleCreatePayloadBuilder.builder(
                ProtectedContainerRegistryCatalogFixtures.containerRegistryRuleCreatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only minimum access level for push is given",
                        valid().minimumAccessLevelForPush(
                                        GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush.MAINTAINER)
                                .minimumAccessLevelForDelete(null)),
                Arguments.of(
                        "only minimum access level for delete is given",
                        valid().minimumAccessLevelForPush(null)
                                .minimumAccessLevelForDelete(
                                        GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete.MAINTAINER)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabContainerRegistryRuleCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
