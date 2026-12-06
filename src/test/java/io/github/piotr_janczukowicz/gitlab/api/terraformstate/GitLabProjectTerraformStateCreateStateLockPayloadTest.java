package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectTerraformStateCreateStateLockPayloadTest {

    private static GitLabProjectTerraformStateCreateStateLockPayloadBuilder valid() {
        return GitLabProjectTerraformStateCreateStateLockPayloadBuilder.builder(
                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("operation", valid().operation(null)),
                Arguments.of("info", valid().info(null)),
                Arguments.of("who", valid().who(null)),
                Arguments.of("version", valid().version(null)),
                Arguments.of("created", valid().created(null)),
                Arguments.of("path", valid().path(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectTerraformStateCreateStateLockPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenIdIsTooLong() {
        final GitLabProjectTerraformStateCreateStateLockPayloadBuilder builder =
                GitLabProjectTerraformStateCreateStateLockPayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload())
                        .id("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdHasTheMaximumLength() {
        final GitLabProjectTerraformStateCreateStateLockPayloadBuilder builder =
                GitLabProjectTerraformStateCreateStateLockPayloadBuilder.builder(
                                TerraformStateCatalogFixtures.projectTerraformStateCreateStateLockPayload())
                        .id("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
