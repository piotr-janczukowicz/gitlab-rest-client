package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabJobStatus;
import java.time.Instant;

public final class ResourceGroupCatalogFixtures {

    private ResourceGroupCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiJobBasic ciJobBasic() {
        return GitLabCiJobBasicBuilder.builder()
                .id(3_000_000_000L)
                .status(GitLabJobStatus.CREATED)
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
                .project(ciJobBasicProject())
                .build();
    }

    public static GitLabCiJobBasicProject ciJobBasicProject() {
        return GitLabCiJobBasicProjectBuilder.builder()
                .ciJobTokenScopeEnabled("ci_job_token_scope_enabled")
                .build();
    }

    public static GitLabCiResourceGroup ciResourceGroup() {
        return GitLabCiResourceGroupBuilder.builder()
                .id(3_000_000_000L)
                .key("production")
                .processMode("unordered")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectResourceGroupUpdatePayload projectResourceGroupUpdatePayload() {
        return GitLabProjectResourceGroupUpdatePayloadBuilder.builder()
                .processMode(GitLabProjectResourceGroupUpdateProcessMode.UNORDERED)
                .build();
    }
}
