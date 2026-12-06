package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectProtectedPackagesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageNamePatternIsNull() {
        final GitLabProjectProtectedPackagesCreatePayloadBuilder builder =
                GitLabProjectProtectedPackagesCreatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload())
                        .packageNamePattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageNamePattern");
    }

    @Test
    void constructor_shouldRefuseNull_whenPackageTypeIsNull() {
        final GitLabProjectProtectedPackagesCreatePayloadBuilder builder =
                GitLabProjectProtectedPackagesCreatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload())
                        .packageType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageType");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectProtectedPackagesCreatePayloadBuilder builder =
                GitLabProjectProtectedPackagesCreatePayloadBuilder.builder(
                                ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload())
                        .minimumAccessLevelForDelete(null)
                        .minimumAccessLevelForPush(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of minimumAccessLevelForDelete or minimumAccessLevelForPush is required");
    }

    private static GitLabProjectProtectedPackagesCreatePayloadBuilder valid() {
        return GitLabProjectProtectedPackagesCreatePayloadBuilder.builder(
                ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only minimum access level for delete is given",
                        valid().minimumAccessLevelForDelete(
                                        GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete.OWNER)
                                .minimumAccessLevelForPush(null)),
                Arguments.of(
                        "only minimum access level for push is given",
                        valid().minimumAccessLevelForDelete(null)
                                .minimumAccessLevelForPush(
                                        GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush.MAINTAINER)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectProtectedPackagesCreatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
