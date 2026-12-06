package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeRequestApprovalSettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupMergeRequestApprovalSettingsUpdatePayloadIsCopied() {
        final GitLabGroupMergeRequestApprovalSettingsUpdatePayload fixture =
                MergeRequestApprovalSettingsCatalogFixtures.groupMergeRequestApprovalSettingsUpdatePayload();

        assertThat(GitLabGroupMergeRequestApprovalSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalSettingIsCopied() {
        final GitLabMergeRequestApprovalSetting fixture =
                MergeRequestApprovalSettingsCatalogFixtures.mergeRequestApprovalSetting();

        assertThat(GitLabMergeRequestApprovalSettingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestApprovalSettingsUpdatePayloadIsCopied() {
        final GitLabProjectMergeRequestApprovalSettingsUpdatePayload fixture =
                MergeRequestApprovalSettingsCatalogFixtures.projectMergeRequestApprovalSettingsUpdatePayload();

        assertThat(GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
