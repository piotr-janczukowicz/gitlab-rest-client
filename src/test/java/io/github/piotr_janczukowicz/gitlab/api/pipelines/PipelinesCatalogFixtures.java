package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class PipelinesCatalogFixtures {

    private PipelinesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiBridge ciBridge() {
        return GitLabCiBridgeBuilder.builder()
                .id(3_000_000_000L)
                .status("waiting_for_resource")
                .stage("deploy")
                .name("deploy_to_production")
                .ref("main")
                .tag(true)
                .coverage(1.5)
                .allowFailure(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .erasedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1.5)
                .queuedDuration(1.5)
                .user(CommonCatalogFixtures.user())
                .commit(CommonCatalogFixtures.commit())
                .pipeline(CommonCatalogFixtures.ciPipelineBasic())
                .failureReason("script_failure")
                .webUrl("https://example.com/foo/bar/-/jobs/1")
                .project(ciBridgeProject())
                .downstreamPipeline(CommonCatalogFixtures.ciPipelineBasic())
                .build();
    }

    public static GitLabCiBridgeProject ciBridgeProject() {
        return GitLabCiBridgeProjectBuilder.builder()
                .ciJobTokenScopeEnabled(true)
                .build();
    }

    public static GitLabCiPipelineMergeRequest ciPipelineMergeRequest() {
        return GitLabCiPipelineMergeRequestBuilder.builder()
                .iid(3_000_000_000L)
                .title("Add rate limiting to the public API")
                .webUrl("https://gitlab.example.com/foo/bar/-/merge_requests/14")
                .build();
    }

    public static GitLabCiPipelineWithMetadata ciPipelineWithMetadata() {
        return GitLabCiPipelineWithMetadataBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .sha("0ec9e58fdfca6cdd6652c083c9edb53abc0bad52")
                .ref("feature-branch")
                .status(GitLabPipelineStatus.CREATED)
                .source("push")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-foss/-/pipelines/61")
                .beforeSha("a91957a858320c0e17f3a0eca7cfacbff50ea29a")
                .tag(true)
                .yamlErrors("widgets:build: needs 'widgets:test'")
                .user(CommonCatalogFixtures.userBasic())
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .committedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .queuedDuration(1)
                .coverage("coverage")
                .detailedStatus(CommonCatalogFixtures.detailedStatusEntity())
                .archived(true)
                .name("Build pipeline")
                .build();
    }

    public static GitLabCiUserPipeline ciUserPipeline() {
        return GitLabCiUserPipelineBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .sha("0ec9e58fdfca6cdd6652c083c9edb53abc0bad52")
                .ref("feature-branch")
                .status(GitLabPipelineStatus.CREATED)
                .source("push")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-foss/-/pipelines/61")
                .name("Build pipeline")
                .project(CommonCatalogFixtures.projectIdentity())
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .queuedDuration(1)
                .detailedStatus(CommonCatalogFixtures.detailedStatusEntity())
                .mergeRequest(ciPipelineMergeRequest())
                .build();
    }

    public static GitLabProjectPipelinesCreatePayload projectPipelinesCreatePayload() {
        return GitLabProjectPipelinesCreatePayloadBuilder.builder()
                .ref("develop")
                .variables(List.of(projectPipelinesCreateVariable()))
                .inputs(Map.of("key", "value"))
                .build();
    }

    public static GitLabProjectPipelinesCreateVariable projectPipelinesCreateVariable() {
        return GitLabProjectPipelinesCreateVariableBuilder.builder()
                .key("UPLOAD_TO_S3")
                .value("true")
                .variableType(GitLabVariableType.ENV_VAR)
                .build();
    }

    public static GitLabProjectPipelinesGetLatestFilter projectPipelinesGetLatestFilter() {
        return GitLabProjectPipelinesGetLatestFilterBuilder.builder().ref("ref").build();
    }

    public static GitLabProjectPipelinesListBridgesFilter projectPipelinesListBridgesFilter() {
        return GitLabProjectPipelinesListBridgesFilterBuilder.builder()
                .scope(List.of("created"))
                .build();
    }

    public static GitLabProjectPipelinesListFilter projectPipelinesListFilter() {
        return GitLabProjectPipelinesListFilterBuilder.builder()
                .source(GitLabProjectPipelinesListSource.UNKNOWN)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .orderBy(GitLabProjectPipelinesListOrderBy.CREATED_AT)
                .sort(GitLabProjectPipelinesListSort.DESC)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectPipelinesListProjectFilter projectPipelinesListProjectFilter() {
        return GitLabProjectPipelinesListProjectFilterBuilder.builder()
                .scope(GitLabProjectPipelinesListProjectScope.RUNNING)
                .status(GitLabPipelineStatus.CREATED)
                .ref("ref")
                .sha("sha")
                .yamlErrors(true)
                .username("username")
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .orderBy(GitLabProjectPipelinesListProjectOrderBy.ID)
                .sort(GitLabProjectPipelinesListProjectSort.ASC)
                .source(GitLabProjectPipelinesListProjectSource.UNKNOWN)
                .name("name")
                .iids(List.of(3_000_000_000L))
                .ids(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectPipelinesListTriggerJobsFilter projectPipelinesListTriggerJobsFilter() {
        return GitLabProjectPipelinesListTriggerJobsFilterBuilder.builder()
                .scope(List.of("created"))
                .build();
    }

    public static GitLabProjectPipelinesMetadataPayload projectPipelinesMetadataPayload() {
        return GitLabProjectPipelinesMetadataPayloadBuilder.builder()
                .name("Deployment to production")
                .build();
    }

    public static GitLabTestCaseEntity testCaseEntity() {
        return GitLabTestCaseEntityBuilder.builder()
                .status("success")
                .name("Security Reports can create an auto-remediation MR")
                .classname("vulnerability_management_spec")
                .file("./spec/test_spec.rb")
                .executionTime(1.5)
                .systemOutput("Failure/Error: is_expected.to eq(3)")
                .stackTrace("Failure/Error: is_expected.to eq(3)")
                .recentFailures(Map.of("key", "value"))
                .attachmentUrl("http://localhost/namespace1/project1/-/jobs/1/artifacts/file/some/path.png")
                .build();
    }

    public static GitLabTestReportEntity testReportEntity() {
        return GitLabTestReportEntityBuilder.builder()
                .totalTime(1.5)
                .totalCount(1)
                .successCount(1)
                .failedCount(1)
                .skippedCount(1)
                .errorCount(1)
                .testSuites(List.of(testSuiteEntity()))
                .build();
    }

    public static GitLabTestReportSummaryEntity testReportSummaryEntity() {
        return GitLabTestReportSummaryEntityBuilder.builder()
                .total(Map.of("key", "value"))
                .testSuites(List.of(testSuiteSummaryEntity()))
                .build();
    }

    public static GitLabTestSuiteEntity testSuiteEntity() {
        return GitLabTestSuiteEntityBuilder.builder()
                .name("test")
                .totalTime(1.5)
                .totalCount(1)
                .successCount(1)
                .failedCount(1)
                .skippedCount(1)
                .errorCount(1)
                .suiteError("JUnit XML parsing failed: 1:1: FATAL: Document is empty")
                .testCases(List.of(testCaseEntity()))
                .build();
    }

    public static GitLabTestSuiteSummaryEntity testSuiteSummaryEntity() {
        return GitLabTestSuiteSummaryEntityBuilder.builder()
                .name("test")
                .totalTime(1.5)
                .totalCount(1)
                .successCount(1)
                .failedCount(1)
                .skippedCount(1)
                .errorCount(1)
                .suiteError("JUnit XML parsing failed: 1:1: FATAL: Document is empty")
                .testCases(List.of(testCaseEntity()))
                .buildIds(List.of(3_000_000_000L))
                .build();
    }
}
