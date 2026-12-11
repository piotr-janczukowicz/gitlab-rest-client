package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class UserApplicationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenUserApplicationsCreateGranularScopeIsCopied() {
        final GitLabUserApplicationsCreateGranularScope fixture =
                UserApplicationsCatalogFixtures.userApplicationsCreateGranularScope();

        assertThat(GitLabUserApplicationsCreateGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserApplicationsCreatePayloadIsCopied() {
        final GitLabUserApplicationsCreatePayload fixture =
                UserApplicationsCatalogFixtures.userApplicationsCreatePayload();

        assertThat(GitLabUserApplicationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserApplicationsUpdateGranularScopeIsCopied() {
        final GitLabUserApplicationsUpdateGranularScope fixture =
                UserApplicationsCatalogFixtures.userApplicationsUpdateGranularScope();

        assertThat(GitLabUserApplicationsUpdateGranularScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserApplicationsUpdatePayloadIsCopied() {
        final GitLabUserApplicationsUpdatePayload fixture =
                UserApplicationsCatalogFixtures.userApplicationsUpdatePayload();

        assertThat(GitLabUserApplicationsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
