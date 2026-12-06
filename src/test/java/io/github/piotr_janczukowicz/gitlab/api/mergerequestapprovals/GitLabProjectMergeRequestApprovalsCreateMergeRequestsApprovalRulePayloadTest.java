package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder builder =
                GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyUserIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload())
                        .userIds(source)
                        .build();

        source.clear();

        assertThat(value.userIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyGroupIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload())
                        .groupIds(source)
                        .build();

        source.clear();

        assertThat(value.groupIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload value =
                GitLabProjectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsCreateMergeRequestsApprovalRulePayload())
                        .usernames(source)
                        .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }
}
