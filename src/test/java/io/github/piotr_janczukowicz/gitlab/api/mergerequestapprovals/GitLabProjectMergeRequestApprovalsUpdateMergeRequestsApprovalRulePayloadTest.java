package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadTest {

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload())
                        .userIds(source)
                        .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload())
                        .groupIds(source)
                        .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsUpdateMergeRequestsApprovalRulePayload())
                        .usernames(source)
                        .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }
}
