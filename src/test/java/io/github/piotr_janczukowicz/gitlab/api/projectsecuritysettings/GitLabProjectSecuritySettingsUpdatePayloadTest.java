package io.github.piotr_janczukowicz.gitlab.api.projectsecuritysettings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectSecuritySettingsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectSecuritySettingsUpdatePayloadBuilder builder =
                GitLabProjectSecuritySettingsUpdatePayloadBuilder.builder(
                                ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload())
                        .secretPushProtectionEnabled(null)
                        .preReceiveSecretDetectionEnabled(null)
                        .fastDependencyPathsEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of secretPushProtectionEnabled, preReceiveSecretDetectionEnabled or fastDependencyPathsEnabled is required");
    }

    private static GitLabProjectSecuritySettingsUpdatePayloadBuilder valid() {
        return GitLabProjectSecuritySettingsUpdatePayloadBuilder.builder(
                ProjectSecuritySettingsCatalogFixtures.projectSecuritySettingsUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only secret push protection enabled is given",
                        valid().secretPushProtectionEnabled(true)
                                .preReceiveSecretDetectionEnabled(null)
                                .fastDependencyPathsEnabled(null)),
                Arguments.of(
                        "only pre receive secret detection enabled is given",
                        valid().secretPushProtectionEnabled(null)
                                .preReceiveSecretDetectionEnabled(true)
                                .fastDependencyPathsEnabled(null)),
                Arguments.of(
                        "only fast dependency paths enabled is given",
                        valid().secretPushProtectionEnabled(null)
                                .preReceiveSecretDetectionEnabled(null)
                                .fastDependencyPathsEnabled(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectSecuritySettingsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
