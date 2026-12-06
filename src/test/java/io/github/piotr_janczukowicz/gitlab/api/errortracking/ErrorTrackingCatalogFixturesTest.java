package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ErrorTrackingCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenErrorTrackingClientKeyIsCopied() {
        final GitLabErrorTrackingClientKey fixture = ErrorTrackingCatalogFixtures.errorTrackingClientKey();

        assertThat(GitLabErrorTrackingClientKeyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenErrorTrackingProjectSettingIsCopied() {
        final GitLabErrorTrackingProjectSetting fixture = ErrorTrackingCatalogFixtures.errorTrackingProjectSetting();

        assertThat(GitLabErrorTrackingProjectSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectErrorTrackingPatchPayloadIsCopied() {
        final GitLabProjectErrorTrackingPatchPayload fixture =
                ErrorTrackingCatalogFixtures.projectErrorTrackingPatchPayload();

        assertThat(GitLabProjectErrorTrackingPatchPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectErrorTrackingUpdatePayloadIsCopied() {
        final GitLabProjectErrorTrackingUpdatePayload fixture =
                ErrorTrackingCatalogFixtures.projectErrorTrackingUpdatePayload();

        assertThat(GitLabProjectErrorTrackingUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
