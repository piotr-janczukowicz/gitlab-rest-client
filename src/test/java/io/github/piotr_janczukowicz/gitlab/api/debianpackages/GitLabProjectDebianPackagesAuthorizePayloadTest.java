package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectDebianPackagesAuthorizePayloadTest {

    @Test
    void constructor_shouldRefuse_whenDistributionDoesNotMatchThePattern() {
        final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder =
                GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload())
                        .component("item")
                        .distribution("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("distribution");
    }

    @Test
    void constructor_shouldRefuse_whenComponentDoesNotMatchThePattern() {
        final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder =
                GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload())
                        .component("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("component");
    }

    @Test
    void constructor_shouldRefuse_whenComponentIsMissingAndDistributionIsGiven() {
        final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder =
                GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload())
                        .distribution("item")
                        .component(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("component is required when distribution is given");
    }

    private static GitLabProjectDebianPackagesAuthorizePayloadBuilder valid() {
        return GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "distribution is null and component is null",
                        valid().distribution(null).component(null)),
                Arguments.of(
                        "distribution and component is given",
                        valid().distribution("item").component("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
