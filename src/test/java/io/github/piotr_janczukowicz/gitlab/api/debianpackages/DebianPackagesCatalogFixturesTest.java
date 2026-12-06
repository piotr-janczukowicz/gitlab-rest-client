package io.github.piotr_janczukowicz.gitlab.api.debianpackages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DebianPackagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectDebianPackagesAuthorizePayloadIsCopied() {
        final GitLabProjectDebianPackagesAuthorizePayload fixture =
                DebianPackagesCatalogFixtures.projectDebianPackagesAuthorizePayload();

        assertThat(GitLabProjectDebianPackagesAuthorizePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
