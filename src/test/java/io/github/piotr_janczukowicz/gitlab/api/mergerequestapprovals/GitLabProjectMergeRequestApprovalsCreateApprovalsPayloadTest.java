package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder builder =
                GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder.builder(
                                MergeRequestApprovalsCatalogFixtures
                                        .projectMergeRequestApprovalsCreateApprovalsPayload())
                        .approvalsBeforeMerge(null)
                        .resetApprovalsOnPush(null)
                        .selectiveCodeOwnerRemovals(null)
                        .disableOverridingApproversPerMergeRequest(null)
                        .mergeRequestsAuthorApproval(null)
                        .mergeRequestsDisableCommittersApproval(null)
                        .requirePasswordToApprove(null)
                        .requireReauthenticationToApprove(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of approvalsBeforeMerge, resetApprovalsOnPush, selectiveCodeOwnerRemovals, disableOverridingApproversPerMergeRequest, mergeRequestsAuthorApproval, mergeRequestsDisableCommittersApproval, requirePasswordToApprove or requireReauthenticationToApprove is required");
    }

    private static GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder valid() {
        return GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder.builder(
                MergeRequestApprovalsCatalogFixtures.projectMergeRequestApprovalsCreateApprovalsPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only approvals before merge is given",
                        valid().approvalsBeforeMerge(1)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only reset approvals on push is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(true)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only selective code owner removals is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(true)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only disable overriding approvers per merge request is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(true)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only merge requests author approval is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(true)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only merge requests disable committers approval is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(true)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only require password to approve is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(true)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only require reauthentication to approve is given",
                        valid().approvalsBeforeMerge(null)
                                .resetApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .disableOverridingApproversPerMergeRequest(null)
                                .mergeRequestsAuthorApproval(null)
                                .mergeRequestsDisableCommittersApproval(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectMergeRequestApprovalsCreateApprovalsPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
