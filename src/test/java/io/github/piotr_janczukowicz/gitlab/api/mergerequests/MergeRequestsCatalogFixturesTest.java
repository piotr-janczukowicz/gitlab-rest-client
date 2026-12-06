package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeRequestsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAiSuggestedReviewerIsCopied() {
        final GitLabAiSuggestedReviewer fixture = MergeRequestsCatalogFixtures.aiSuggestedReviewer();

        assertThat(GitLabAiSuggestedReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupMergeRequestsListFilterIsCopied() {
        final GitLabGroupMergeRequestsListFilter fixture = MergeRequestsCatalogFixtures.groupMergeRequestsListFilter();

        assertThat(GitLabGroupMergeRequestsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceMergeRequestsListFilterIsCopied() {
        final GitLabInstanceMergeRequestsListFilter fixture =
                MergeRequestsCatalogFixtures.instanceMergeRequestsListFilter();

        assertThat(GitLabInstanceMergeRequestsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalStateIsCopied() {
        final GitLabMergeRequestApprovalState fixture = MergeRequestsCatalogFixtures.mergeRequestApprovalState();

        assertThat(GitLabMergeRequestApprovalStateBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestApprovalStateRuleIsCopied() {
        final GitLabMergeRequestApprovalStateRule fixture =
                MergeRequestsCatalogFixtures.mergeRequestApprovalStateRule();

        assertThat(GitLabMergeRequestApprovalStateRuleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestChangesIsCopied() {
        final GitLabMergeRequestChanges fixture = MergeRequestsCatalogFixtures.mergeRequestChanges();

        assertThat(GitLabMergeRequestChangesBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestChangesUserIsCopied() {
        final GitLabMergeRequestChangesUser fixture = MergeRequestsCatalogFixtures.mergeRequestChangesUser();

        assertThat(GitLabMergeRequestChangesUserBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDependencyIsCopied() {
        final GitLabMergeRequestDependency fixture = MergeRequestsCatalogFixtures.mergeRequestDependency();

        assertThat(GitLabMergeRequestDependencyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDiffIsCopied() {
        final GitLabMergeRequestDiff fixture = MergeRequestsCatalogFixtures.mergeRequestDiff();

        assertThat(GitLabMergeRequestDiffBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestDiffFullIsCopied() {
        final GitLabMergeRequestDiffFull fixture = MergeRequestsCatalogFixtures.mergeRequestDiffFull();

        assertThat(GitLabMergeRequestDiffFullBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestReviewerIsCopied() {
        final GitLabMergeRequestReviewer fixture = MergeRequestsCatalogFixtures.mergeRequestReviewer();

        assertThat(GitLabMergeRequestReviewerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsStatusCheckResponseIsCopied() {
        final GitLabMergeRequestsStatusCheckResponse fixture =
                MergeRequestsCatalogFixtures.mergeRequestsStatusCheckResponse();

        assertThat(GitLabMergeRequestsStatusCheckResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsStatusCheckResponseExternalStatusCheckIsCopied() {
        final GitLabMergeRequestsStatusCheckResponseExternalStatusCheck fixture =
                MergeRequestsCatalogFixtures.mergeRequestsStatusCheckResponseExternalStatusCheck();

        assertThat(GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsAddSpentTimePayloadIsCopied() {
        final GitLabProjectMergeRequestsAddSpentTimePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsAddSpentTimePayload();

        assertThat(GitLabProjectMergeRequestsAddSpentTimePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsApprovePayloadIsCopied() {
        final GitLabProjectMergeRequestsApprovePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsApprovePayload();

        assertThat(GitLabProjectMergeRequestsApprovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsCreateBlockPayloadIsCopied() {
        final GitLabProjectMergeRequestsCreateBlockPayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateBlockPayload();

        assertThat(GitLabProjectMergeRequestsCreateBlockPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsCreatePayloadIsCopied() {
        final GitLabProjectMergeRequestsCreatePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePayload();

        assertThat(GitLabProjectMergeRequestsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsCreatePipelinePayloadIsCopied() {
        final GitLabProjectMergeRequestsCreatePipelinePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsCreatePipelinePayload();

        assertThat(GitLabProjectMergeRequestsCreatePipelinePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsCreateStatusCheckResponsePayloadIsCopied() {
        final GitLabProjectMergeRequestsCreateStatusCheckResponsePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsCreateStatusCheckResponsePayload();

        assertThat(GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsGetChangesFilterIsCopied() {
        final GitLabProjectMergeRequestsGetChangesFilter fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsGetChangesFilter();

        assertThat(GitLabProjectMergeRequestsGetChangesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsGetFilterIsCopied() {
        final GitLabProjectMergeRequestsGetFilter fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsGetFilter();

        assertThat(GitLabProjectMergeRequestsGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsGetVersionFilterIsCopied() {
        final GitLabProjectMergeRequestsGetVersionFilter fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsGetVersionFilter();

        assertThat(GitLabProjectMergeRequestsGetVersionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsListDiffsFilterIsCopied() {
        final GitLabProjectMergeRequestsListDiffsFilter fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsListDiffsFilter();

        assertThat(GitLabProjectMergeRequestsListDiffsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsListFilterIsCopied() {
        final GitLabProjectMergeRequestsListFilter fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsListFilter();

        assertThat(GitLabProjectMergeRequestsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsMergePayloadIsCopied() {
        final GitLabProjectMergeRequestsMergePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsMergePayload();

        assertThat(GitLabProjectMergeRequestsMergePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsRebasePayloadIsCopied() {
        final GitLabProjectMergeRequestsRebasePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsRebasePayload();

        assertThat(GitLabProjectMergeRequestsRebasePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsTimeEstimatePayloadIsCopied() {
        final GitLabProjectMergeRequestsTimeEstimatePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsTimeEstimatePayload();

        assertThat(GitLabProjectMergeRequestsTimeEstimatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestsUpdatePayloadIsCopied() {
        final GitLabProjectMergeRequestsUpdatePayload fixture =
                MergeRequestsCatalogFixtures.projectMergeRequestsUpdatePayload();

        assertThat(GitLabProjectMergeRequestsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSuggestedReviewerCreatePayloadIsCopied() {
        final GitLabProjectSuggestedReviewerCreatePayload fixture =
                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreatePayload();

        assertThat(GitLabProjectSuggestedReviewerCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectSuggestedReviewerCreateSuggestionIsCopied() {
        final GitLabProjectSuggestedReviewerCreateSuggestion fixture =
                MergeRequestsCatalogFixtures.projectSuggestedReviewerCreateSuggestion();

        assertThat(GitLabProjectSuggestedReviewerCreateSuggestionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
