package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PipelinesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiBridgeIsCopied() {
        final GitLabCiBridge fixture = PipelinesCatalogFixtures.ciBridge();

        assertThat(GitLabCiBridgeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiBridgeProjectIsCopied() {
        final GitLabCiBridgeProject fixture = PipelinesCatalogFixtures.ciBridgeProject();

        assertThat(GitLabCiBridgeProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineMergeRequestIsCopied() {
        final GitLabCiPipelineMergeRequest fixture = PipelinesCatalogFixtures.ciPipelineMergeRequest();

        assertThat(GitLabCiPipelineMergeRequestBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiPipelineWithMetadataIsCopied() {
        final GitLabCiPipelineWithMetadata fixture = PipelinesCatalogFixtures.ciPipelineWithMetadata();

        assertThat(GitLabCiPipelineWithMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCiUserPipelineIsCopied() {
        final GitLabCiUserPipeline fixture = PipelinesCatalogFixtures.ciUserPipeline();

        assertThat(GitLabCiUserPipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesCreatePayloadIsCopied() {
        final GitLabProjectPipelinesCreatePayload fixture = PipelinesCatalogFixtures.projectPipelinesCreatePayload();

        assertThat(GitLabProjectPipelinesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesCreateVariableIsCopied() {
        final GitLabProjectPipelinesCreateVariable fixture = PipelinesCatalogFixtures.projectPipelinesCreateVariable();

        assertThat(GitLabProjectPipelinesCreateVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesGetLatestFilterIsCopied() {
        final GitLabProjectPipelinesGetLatestFilter fixture =
                PipelinesCatalogFixtures.projectPipelinesGetLatestFilter();

        assertThat(GitLabProjectPipelinesGetLatestFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesListBridgesFilterIsCopied() {
        final GitLabProjectPipelinesListBridgesFilter fixture =
                PipelinesCatalogFixtures.projectPipelinesListBridgesFilter();

        assertThat(GitLabProjectPipelinesListBridgesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesListFilterIsCopied() {
        final GitLabProjectPipelinesListFilter fixture = PipelinesCatalogFixtures.projectPipelinesListFilter();

        assertThat(GitLabProjectPipelinesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesListProjectFilterIsCopied() {
        final GitLabProjectPipelinesListProjectFilter fixture =
                PipelinesCatalogFixtures.projectPipelinesListProjectFilter();

        assertThat(GitLabProjectPipelinesListProjectFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesListTriggerJobsFilterIsCopied() {
        final GitLabProjectPipelinesListTriggerJobsFilter fixture =
                PipelinesCatalogFixtures.projectPipelinesListTriggerJobsFilter();

        assertThat(GitLabProjectPipelinesListTriggerJobsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPipelinesMetadataPayloadIsCopied() {
        final GitLabProjectPipelinesMetadataPayload fixture =
                PipelinesCatalogFixtures.projectPipelinesMetadataPayload();

        assertThat(GitLabProjectPipelinesMetadataPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTestCaseEntityIsCopied() {
        final GitLabTestCaseEntity fixture = PipelinesCatalogFixtures.testCaseEntity();

        assertThat(GitLabTestCaseEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTestReportEntityIsCopied() {
        final GitLabTestReportEntity fixture = PipelinesCatalogFixtures.testReportEntity();

        assertThat(GitLabTestReportEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTestReportSummaryEntityIsCopied() {
        final GitLabTestReportSummaryEntity fixture = PipelinesCatalogFixtures.testReportSummaryEntity();

        assertThat(GitLabTestReportSummaryEntityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTestSuiteEntityIsCopied() {
        final GitLabTestSuiteEntity fixture = PipelinesCatalogFixtures.testSuiteEntity();

        assertThat(GitLabTestSuiteEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTestSuiteSummaryEntityIsCopied() {
        final GitLabTestSuiteSummaryEntity fixture = PipelinesCatalogFixtures.testSuiteSummaryEntity();

        assertThat(GitLabTestSuiteSummaryEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
