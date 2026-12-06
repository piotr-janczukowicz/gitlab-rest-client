package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState;
import java.time.Instant;

public final class MergeTrainsCatalogFixtures {

    private MergeTrainsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMergeRequestSimple mergeRequestSimple() {
        return GitLabMergeRequestSimpleBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Test MR 1580978354")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabMergeRequestState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .webUrl("http://local.gitlab.test:8181/root/merge-train-race-condition/-/merge_requests/59")
                .build();
    }

    public static GitLabMergeTrainsCar mergeTrainsCar() {
        return GitLabMergeTrainsCarBuilder.builder()
                .id(3_000_000_000L)
                .mergeRequest(mergeRequestSimple())
                .user(CommonCatalogFixtures.userBasic())
                .pipeline(CommonCatalogFixtures.ciPipelineBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .targetBranch("develop")
                .status(GitLabMergeTrainsCarStatus.IDLE)
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .duration(1)
                .build();
    }

    public static GitLabProjectMergeTrainsCreateMergeRequestPayload projectMergeTrainsCreateMergeRequestPayload() {
        return GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder.builder()
                .sha("sha")
                .squash(true)
                .whenPipelineSucceeds(true)
                .autoMerge(true)
                .build();
    }

    public static GitLabProjectMergeTrainsListByTargetBranchFilter projectMergeTrainsListByTargetBranchFilter() {
        return GitLabProjectMergeTrainsListByTargetBranchFilterBuilder.builder()
                .scope(GitLabProjectMergeTrainsListByTargetBranchScope.ACTIVE)
                .sort(GitLabProjectMergeTrainsListByTargetBranchSort.ASC)
                .build();
    }

    public static GitLabProjectMergeTrainsListFilter projectMergeTrainsListFilter() {
        return GitLabProjectMergeTrainsListFilterBuilder.builder()
                .scope(GitLabProjectMergeTrainsListScope.ACTIVE)
                .sort(GitLabProjectMergeTrainsListSort.ASC)
                .build();
    }
}
