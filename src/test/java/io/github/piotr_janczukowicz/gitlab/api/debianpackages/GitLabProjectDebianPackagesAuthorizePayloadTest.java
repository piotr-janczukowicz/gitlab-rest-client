package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectDebianPackagesAuthorizePayloadTest {

    @Test
    void constructor_shouldRefuse_whenDistributionDoesNotMatchThePattern() {
        final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder =
                GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload())
                        .distribution("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("distribution");
    }

    @Test
    void constructor_shouldRefuseNull_whenComponentIsNull() {
        final GitLabProjectDebianPackagesAuthorizePayloadBuilder builder =
                GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(
                                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload())
                        .component(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("component");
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
}
