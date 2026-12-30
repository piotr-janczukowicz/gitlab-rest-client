package io.github.piotr_janczukowicz.gitlab.api.applications;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ApplicationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationsCreateGranularScopeIsCopied() {
        final GitLabApplicationsCreateGranularScope fixture =
                ApplicationsCatalogFixtures.applicationsCreateGranularScope();

        assertThat(GitLabApplicationsCreateGranularScopeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationsCreatePayloadIsCopied() {
        final GitLabApplicationsCreatePayload fixture = ApplicationsCatalogFixtures.applicationsCreatePayload();

        assertThat(GitLabApplicationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationsUpdateGranularScopeIsCopied() {
        final GitLabApplicationsUpdateGranularScope fixture =
                ApplicationsCatalogFixtures.applicationsUpdateGranularScope();

        assertThat(GitLabApplicationsUpdateGranularScopeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationsUpdatePayloadIsCopied() {
        final GitLabApplicationsUpdatePayload fixture = ApplicationsCatalogFixtures.applicationsUpdatePayload();

        assertThat(GitLabApplicationsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
