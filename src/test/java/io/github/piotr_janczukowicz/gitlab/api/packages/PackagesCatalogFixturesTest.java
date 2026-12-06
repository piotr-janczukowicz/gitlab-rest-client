package io.github.piotr_janczukowicz.gitlab.api.packages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PackagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenPackageFileIsCopied() {
        final GitLabPackageFile fixture = PackagesCatalogFixtures.packageFile();

        assertThat(GitLabPackageFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesAuthorizeGenericByPathPayloadIsCopied() {
        final GitLabProjectPackagesAuthorizeGenericByPathPayload fixture =
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericByPathPayload();

        assertThat(GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesAuthorizeGenericPayloadIsCopied() {
        final GitLabProjectPackagesAuthorizeGenericPayload fixture =
                PackagesCatalogFixtures.projectPackagesAuthorizeGenericPayload();

        assertThat(GitLabProjectPackagesAuthorizeGenericPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesCallGenericByPathFilterIsCopied() {
        final GitLabProjectPackagesCallGenericByPathFilter fixture =
                PackagesCatalogFixtures.projectPackagesCallGenericByPathFilter();

        assertThat(GitLabProjectPackagesCallGenericByPathFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesCallGenericFilterIsCopied() {
        final GitLabProjectPackagesCallGenericFilter fixture =
                PackagesCatalogFixtures.projectPackagesCallGenericFilter();

        assertThat(GitLabProjectPackagesCallGenericFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesGetPackageFilesDownloadFilterIsCopied() {
        final GitLabProjectPackagesGetPackageFilesDownloadFilter fixture =
                PackagesCatalogFixtures.projectPackagesGetPackageFilesDownloadFilter();

        assertThat(GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesListFilterIsCopied() {
        final GitLabProjectPackagesListFilter fixture = PackagesCatalogFixtures.projectPackagesListFilter();

        assertThat(GitLabProjectPackagesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesListPackageFilesFilterIsCopied() {
        final GitLabProjectPackagesListPackageFilesFilter fixture =
                PackagesCatalogFixtures.projectPackagesListPackageFilesFilter();

        assertThat(GitLabProjectPackagesListPackageFilesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectPackagesListPipelinesFilterIsCopied() {
        final GitLabProjectPackagesListPipelinesFilter fixture =
                PackagesCatalogFixtures.projectPackagesListPipelinesFilter();

        assertThat(GitLabProjectPackagesListPipelinesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
