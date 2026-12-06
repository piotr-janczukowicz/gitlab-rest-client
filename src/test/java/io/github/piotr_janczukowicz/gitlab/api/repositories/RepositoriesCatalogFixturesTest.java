package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoriesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBatchBlobIsCopied() {
        final GitLabBatchBlob fixture = RepositoriesCatalogFixtures.batchBlob();

        assertThat(GitLabBatchBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenChangedPathIsCopied() {
        final GitLabChangedPath fixture = RepositoriesCatalogFixtures.changedPath();

        assertThat(GitLabChangedPathBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenChangelogIsCopied() {
        final GitLabChangelog fixture = RepositoriesCatalogFixtures.changelog();

        assertThat(GitLabChangelogBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCompareIsCopied() {
        final GitLabCompare fixture = RepositoriesCatalogFixtures.compare();

        assertThat(GitLabCompareBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenContributorIsCopied() {
        final GitLabContributor fixture = RepositoriesCatalogFixtures.contributor();

        assertThat(GitLabContributorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiffStatIsCopied() {
        final GitLabDiffStat fixture = RepositoriesCatalogFixtures.diffStat();

        assertThat(GitLabDiffStatBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDivergingCommitCountIsCopied() {
        final GitLabDivergingCommitCount fixture = RepositoriesCatalogFixtures.divergingCommitCount();

        assertThat(GitLabDivergingCommitCountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesBatchBlobFileIsCopied() {
        final GitLabProjectRepositoriesBatchBlobFile fixture =
                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobFile();

        assertThat(GitLabProjectRepositoriesBatchBlobFileBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesBatchBlobPayloadIsCopied() {
        final GitLabProjectRepositoriesBatchBlobPayload fixture =
                RepositoriesCatalogFixtures.projectRepositoriesBatchBlobPayload();

        assertThat(GitLabProjectRepositoriesBatchBlobPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesCallArchiveFilterIsCopied() {
        final GitLabProjectRepositoriesCallArchiveFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesCallArchiveFilter();

        assertThat(GitLabProjectRepositoriesCallArchiveFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesCreateChangelogPayloadIsCopied() {
        final GitLabProjectRepositoriesCreateChangelogPayload fixture =
                RepositoriesCatalogFixtures.projectRepositoriesCreateChangelogPayload();

        assertThat(GitLabProjectRepositoriesCreateChangelogPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesGetChangelogFilterIsCopied() {
        final GitLabProjectRepositoriesGetChangelogFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesGetChangelogFilter();

        assertThat(GitLabProjectRepositoriesGetChangelogFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesGetCompareFilterIsCopied() {
        final GitLabProjectRepositoriesGetCompareFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesGetCompareFilter();

        assertThat(GitLabProjectRepositoriesGetCompareFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesGetDivergingCommitsFilterIsCopied() {
        final GitLabProjectRepositoriesGetDivergingCommitsFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesGetDivergingCommitsFilter();

        assertThat(GitLabProjectRepositoriesGetDivergingCommitsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesGetHealthFilterIsCopied() {
        final GitLabProjectRepositoriesGetHealthFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesGetHealthFilter();

        assertThat(GitLabProjectRepositoriesGetHealthFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesGetMergeBaseFilterIsCopied() {
        final GitLabProjectRepositoriesGetMergeBaseFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesGetMergeBaseFilter();

        assertThat(GitLabProjectRepositoriesGetMergeBaseFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesListChangedPathsFilterIsCopied() {
        final GitLabProjectRepositoriesListChangedPathsFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesListChangedPathsFilter();

        assertThat(GitLabProjectRepositoriesListChangedPathsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesListContributorsFilterIsCopied() {
        final GitLabProjectRepositoriesListContributorsFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesListContributorsFilter();

        assertThat(GitLabProjectRepositoriesListContributorsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesListDiffStatsFilterIsCopied() {
        final GitLabProjectRepositoriesListDiffStatsFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesListDiffStatsFilter();

        assertThat(GitLabProjectRepositoriesListDiffStatsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoriesListTreeFilterIsCopied() {
        final GitLabProjectRepositoriesListTreeFilter fixture =
                RepositoriesCatalogFixtures.projectRepositoriesListTreeFilter();

        assertThat(GitLabProjectRepositoriesListTreeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthIsCopied() {
        final GitLabRepositoryHealth fixture = RepositoriesCatalogFixtures.repositoryHealth();

        assertThat(GitLabRepositoryHealthBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthBitmapIsCopied() {
        final GitLabRepositoryHealthBitmap fixture = RepositoriesCatalogFixtures.repositoryHealthBitmap();

        assertThat(GitLabRepositoryHealthBitmapBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthCommitGraphIsCopied() {
        final GitLabRepositoryHealthCommitGraph fixture = RepositoriesCatalogFixtures.repositoryHealthCommitGraph();

        assertThat(GitLabRepositoryHealthCommitGraphBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthLastFullRepackIsCopied() {
        final GitLabRepositoryHealthLastFullRepack fixture =
                RepositoriesCatalogFixtures.repositoryHealthLastFullRepack();

        assertThat(GitLabRepositoryHealthLastFullRepackBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthMultiPackIndexIsCopied() {
        final GitLabRepositoryHealthMultiPackIndex fixture =
                RepositoriesCatalogFixtures.repositoryHealthMultiPackIndex();

        assertThat(GitLabRepositoryHealthMultiPackIndexBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthObjectsIsCopied() {
        final GitLabRepositoryHealthObjects fixture = RepositoriesCatalogFixtures.repositoryHealthObjects();

        assertThat(GitLabRepositoryHealthObjectsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRepositoryHealthReferencesIsCopied() {
        final GitLabRepositoryHealthReferences fixture = RepositoriesCatalogFixtures.repositoryHealthReferences();

        assertThat(GitLabRepositoryHealthReferencesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenTreeObjectIsCopied() {
        final GitLabTreeObject fixture = RepositoriesCatalogFixtures.treeObject();

        assertThat(GitLabTreeObjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
