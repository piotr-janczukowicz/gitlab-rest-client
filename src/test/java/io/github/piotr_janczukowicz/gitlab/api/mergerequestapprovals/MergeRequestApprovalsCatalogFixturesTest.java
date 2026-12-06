package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeRequestApprovalsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApprovalSettingsIsCopied() {
        final GitLabApprovalSettings fixture = MergeRequestApprovalsCatalogFixtures.approvalSettings();

        assertThat(GitLabApprovalSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApprovalStateIsCopied() {
        final GitLabApprovalState fixture = MergeRequestApprovalsCatalogFixtures.approvalState();

        assertThat(GitLabApprovalStateBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApproverIsCopied() {
        final GitLabApprover fixture = MergeRequestApprovalsCatalogFixtures.approver();

        assertThat(GitLabApproverBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApproverGroupIsCopied() {
        final GitLabApproverGroup fixture = MergeRequestApprovalsCatalogFixtures.approverGroup();

        assertThat(GitLabApproverGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalRuleIsCopied() {
        final GitLabMergeRequestApprovalRule fixture = MergeRequestApprovalsCatalogFixtures.mergeRequestApprovalRule();

        assertThat(GitLabMergeRequestApprovalRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestApprovalsCreateApprovalsPayloadIsCopied() {
        final GitLabProjectMergeRequestApprovalsCreateApprovalsPayload fixture =
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload();

        assertThat(GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadIsCopied() {
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload fixture =
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload();

        assertThat(GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadIsCopied() {
        final GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayload fixture =
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateRequestsApprovalsPayload();

        assertThat(GitLabProjectMergeRequestApprovalsCreateRequestsApprovalsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadIsCopied() {
        final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload fixture =
                MergeRequestApprovalsCatalogFixtures
                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload();

        assertThat(GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
