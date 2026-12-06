package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProtectedPackagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesProtectionRuleIsCopied() {
        final GitLabProjectPackagesProtectionRule fixture =
                ProtectedPackagesCatalogFixtures.projectPackagesProtectionRule();

        assertThat(GitLabProjectPackagesProtectionRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedPackagesCreatePayloadIsCopied() {
        final GitLabProjectProtectedPackagesCreatePayload fixture =
                ProtectedPackagesCatalogFixtures.projectProtectedPackagesCreatePayload();

        assertThat(GitLabProjectProtectedPackagesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedPackagesUpdatePayloadIsCopied() {
        final GitLabProjectProtectedPackagesUpdatePayload fixture =
                ProtectedPackagesCatalogFixtures.projectProtectedPackagesUpdatePayload();

        assertThat(GitLabProjectProtectedPackagesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
