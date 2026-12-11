package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class RepositoriesCatalogFixtures {

    private RepositoriesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBatchBlob batchBlob() {
        return GitLabBatchBlobBuilder.builder()
                .path("app/models/user.rb")
                .ref("main")
                .size(3_000_000_000L)
                .truncated(true)
                .encoding("base64")
                .content("VGhpcyBpcyBhIGZpbGU=")
                .build();
    }

    public static GitLabChangedPath changedPath() {
        return GitLabChangedPathBuilder.builder()
                .status("MODIFIED")
                .path("app/models/user.rb")
                .oldPath("app/models/user.rb")
                .oldMode("100644")
                .newMode("100644")
                .build();
    }

    public static GitLabChangelog changelog() {
        return GitLabChangelogBuilder.builder().notes("## 1.0.0 (2023-01-01)").build();
    }

    public static GitLabCompare compare() {
        return GitLabCompareBuilder.builder()
                .commit(CommonCatalogFixtures.commit())
                .commits(List.of(CommonCatalogFixtures.commit()))
                .diffs(List.of(CommonCatalogFixtures.diff()))
                .compareTimeout(true)
                .compareSameRef(true)
                .webUrl("https://gitlab.example.com/gitlab/gitlab-foss/-/compare/main...feature")
                .build();
    }

    public static GitLabContributor contributor() {
        return GitLabContributorBuilder.builder()
                .name("John Doe")
                .email("johndoe@example.com")
                .commits(1)
                .additions(1)
                .deletions(1)
                .build();
    }

    public static GitLabDiffStat diffStat() {
        return GitLabDiffStatBuilder.builder()
                .path("app/models/user.rb")
                .oldPath("app/models/user.rb")
                .additions(1)
                .deletions(1)
                .build();
    }

    public static GitLabDivergingCommitCount divergingCommitCount() {
        return GitLabDivergingCommitCountBuilder.builder().behind(1).ahead(1).build();
    }

    public static GitLabProjectRepositoriesBatchBlobFile projectRepositoriesBatchBlobFile() {
        return GitLabProjectRepositoriesBatchBlobFileBuilder.builder()
                .path("app/models/user.rb")
                .ref("main")
                .build();
    }

    public static GitLabProjectRepositoriesBatchBlobPayload projectRepositoriesBatchBlobPayload() {
        return GitLabProjectRepositoriesBatchBlobPayloadBuilder.builder()
                .files(List.of(projectRepositoriesBatchBlobFile()))
                .build();
    }

    public static GitLabProjectRepositoriesCallArchiveFilter projectRepositoriesCallArchiveFilter() {
        return GitLabProjectRepositoriesCallArchiveFilterBuilder.builder()
                .sha("sha")
                .refType(GitLabProjectRepositoriesCallArchiveRefType.HEADS)
                .format("format")
                .path("path")
                .includeLfsBlobs(true)
                .excludePaths(List.of("exclude_path"))
                .build();
    }

    public static GitLabProjectRepositoriesCreateChangelogPayload projectRepositoriesCreateChangelogPayload() {
        return GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder()
                .version("1.0.0")
                .from("ed899a2f4b50b4370feeea94676502b42383c746")
                .to("6104942438c14ec7bd21c6cd5bd995272b3faff6")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .trailer("Changelog")
                .configFile(".gitlab/changelog_config.yml")
                .configFileRef("main")
                .branch("main")
                .file("CHANGELOG.md")
                .message("Initial commit")
                .build();
    }

    public static GitLabProjectRepositoriesGetChangelogFilter projectRepositoriesGetChangelogFilter() {
        return GitLabProjectRepositoriesGetChangelogFilterBuilder.builder()
                .version("1.2.3")
                .from("from")
                .to("to")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .trailer("trailer")
                .configFile("config_file")
                .configFileRef("config_file_ref")
                .build();
    }

    public static GitLabProjectRepositoriesGetCompareFilter projectRepositoriesGetCompareFilter() {
        return GitLabProjectRepositoriesGetCompareFilterBuilder.builder()
                .from("from")
                .to("to")
                .fromProjectId(3_000_000_000L)
                .straight(true)
                .unidiff(true)
                .build();
    }

    public static GitLabProjectRepositoriesGetDivergingCommitsFilter projectRepositoriesGetDivergingCommitsFilter() {
        return GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder()
                .from("from")
                .to("to")
                .maxCount(1)
                .build();
    }

    public static GitLabProjectRepositoriesGetHealthFilter projectRepositoriesGetHealthFilter() {
        return GitLabProjectRepositoriesGetHealthFilterBuilder.builder()
                .generate(true)
                .build();
    }

    public static GitLabProjectRepositoriesGetMergeBaseFilter projectRepositoriesGetMergeBaseFilter() {
        return GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder()
                .refs(List.of("ref"))
                .build();
    }

    public static GitLabProjectRepositoriesListChangedPathsFilter projectRepositoriesListChangedPathsFilter() {
        return GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder()
                .from("from")
                .to("to")
                .findRenames(true)
                .build();
    }

    public static GitLabProjectRepositoriesListContributorsFilter projectRepositoriesListContributorsFilter() {
        return GitLabProjectRepositoriesListContributorsFilterBuilder.builder()
                .ref("ref")
                .orderBy(GitLabProjectRepositoriesListContributorsOrderBy.EMAIL)
                .sort(GitLabProjectRepositoriesListContributorsSort.ASC)
                .build();
    }

    public static GitLabProjectRepositoriesListDiffStatsFilter projectRepositoriesListDiffStatsFilter() {
        return GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder()
                .from("from")
                .to("to")
                .build();
    }

    public static GitLabProjectRepositoriesListTreeFilter projectRepositoriesListTreeFilter() {
        return GitLabProjectRepositoriesListTreeFilterBuilder.builder()
                .ref("ref")
                .path("path")
                .recursive(true)
                .withLastCommit(true)
                .pageToken("page_token")
                .build();
    }

    public static GitLabRepositoryHealth repositoryHealth() {
        return GitLabRepositoryHealthBuilder.builder()
                .size(3_000_000_000L)
                .references(repositoryHealthReferences())
                .objects(repositoryHealthObjects())
                .commitGraph(repositoryHealthCommitGraph())
                .bitmap(repositoryHealthBitmap())
                .multiPackIndex(repositoryHealthMultiPackIndex())
                .multiPackIndexBitmap(repositoryHealthBitmap())
                .alternates(Map.of("key", "value"))
                .isObjectPool(true)
                .lastFullRepack(repositoryHealthLastFullRepack())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabRepositoryHealthBitmap repositoryHealthBitmap() {
        return GitLabRepositoryHealthBitmapBuilder.builder()
                .hasHashCache(true)
                .hasLookupTable(true)
                .version(1)
                .build();
    }

    public static GitLabRepositoryHealthCommitGraph repositoryHealthCommitGraph() {
        return GitLabRepositoryHealthCommitGraphBuilder.builder()
                .commitGraphChainLength(1)
                .hasBloomFilters(true)
                .hasGenerationData(true)
                .hasGenerationDataOverflow(true)
                .build();
    }

    public static GitLabRepositoryHealthLastFullRepack repositoryHealthLastFullRepack() {
        return GitLabRepositoryHealthLastFullRepackBuilder.builder()
                .seconds(1)
                .nanos(1)
                .build();
    }

    public static GitLabRepositoryHealthMultiPackIndex repositoryHealthMultiPackIndex() {
        return GitLabRepositoryHealthMultiPackIndexBuilder.builder()
                .packfileCount(1)
                .version(1)
                .build();
    }

    public static GitLabRepositoryHealthObjects repositoryHealthObjects() {
        return GitLabRepositoryHealthObjectsBuilder.builder()
                .size(3_000_000_000L)
                .recentSize(3_000_000_000L)
                .staleSize(3_000_000_000L)
                .keepSize(3_000_000_000L)
                .packfileCount(1)
                .reverseIndexCount(1)
                .cruftCount(1)
                .keepCount(1)
                .looseObjectsCount(1)
                .staleLooseObjectsCount(1)
                .looseObjectsGarbageCount(1)
                .build();
    }

    public static GitLabRepositoryHealthReferences repositoryHealthReferences() {
        return GitLabRepositoryHealthReferencesBuilder.builder()
                .looseCount(1)
                .packedSize(3_000_000_000L)
                .referenceBackend("reference_backend")
                .build();
    }

    public static GitLabTreeObject treeObject() {
        return GitLabTreeObjectBuilder.builder()
                .id("a1e8f8d745cc87e3a9248358d9352bb7f9a0aeba")
                .name("html")
                .type("tree")
                .path("files/html")
                .mode("040000")
                .lastCommit(CommonCatalogFixtures.commit())
                .build();
    }
}
