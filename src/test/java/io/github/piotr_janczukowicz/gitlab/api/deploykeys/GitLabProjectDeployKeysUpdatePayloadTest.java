package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectDeployKeysUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectDeployKeysUpdatePayloadBuilder builder = GitLabProjectDeployKeysUpdatePayloadBuilder.builder(
                        DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload())
                .title(null)
                .canPush(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of title or canPush is required");
    }

    private static GitLabProjectDeployKeysUpdatePayloadBuilder valid() {
        return GitLabProjectDeployKeysUpdatePayloadBuilder.builder(
                DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only title is given", valid().title("item").canPush(null)),
                Arguments.of("only can push is given", valid().title(null).canPush(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectDeployKeysUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
