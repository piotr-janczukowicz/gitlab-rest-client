package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovalsettings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectMergeRequestApprovalSettingsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder builder =
                GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder.builder(
                                MergeRequestApprovalSettingsCatalogFixtures
                                        .projectMergeRequestApprovalSettingsUpdatePayload())
                        .allowAuthorApproval(null)
                        .allowCommitterApproval(null)
                        .allowOverridesToApproverListPerMergeRequest(null)
                        .retainApprovalsOnPush(null)
                        .selectiveCodeOwnerRemovals(null)
                        .requirePasswordToApprove(null)
                        .requireReauthenticationToApprove(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of allowAuthorApproval, allowCommitterApproval, allowOverridesToApproverListPerMergeRequest, retainApprovalsOnPush, selectiveCodeOwnerRemovals, requirePasswordToApprove or requireReauthenticationToApprove is required");
    }

    private static GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder valid() {
        return GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder.builder(
                MergeRequestApprovalSettingsCatalogFixtures.projectMergeRequestApprovalSettingsUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only allow author approval is given",
                        valid().allowAuthorApproval(true)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only allow committer approval is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(true)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only allow overrides to approver list per merge request is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(true)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only retain approvals on push is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(true)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only selective code owner removals is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(true)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only require password to approve is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(true)
                                .requireReauthenticationToApprove(null)),
                Arguments.of(
                        "only require reauthentication to approve is given",
                        valid().allowAuthorApproval(null)
                                .allowCommitterApproval(null)
                                .allowOverridesToApproverListPerMergeRequest(null)
                                .retainApprovalsOnPush(null)
                                .selectiveCodeOwnerRemovals(null)
                                .requirePasswordToApprove(null)
                                .requireReauthenticationToApprove(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectMergeRequestApprovalSettingsUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
