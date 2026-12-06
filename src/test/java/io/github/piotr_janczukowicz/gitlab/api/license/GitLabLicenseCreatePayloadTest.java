package io.github.piotr_janczukowicz.gitlab.api.license;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLicenseCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLicenseIsNull() {
        final GitLabLicenseCreatePayloadBuilder builder = GitLabLicenseCreatePayloadBuilder.builder(
                        LicenseCatalogFixtures.licenseCreatePayload())
                .license(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("license");
    }
}
