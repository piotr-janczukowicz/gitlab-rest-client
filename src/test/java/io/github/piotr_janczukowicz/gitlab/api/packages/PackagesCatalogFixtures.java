package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import java.time.Instant;
import java.util.List;

public final class PackagesCatalogFixtures {

    private PackagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabPackageFile packageFile() {
        return GitLabPackageFileBuilder.builder()
                .id(3_000_000_000L)
                .packageId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .fileName("my-app-1.5-20181107.152550-1.jar")
                .size(3_000_000_000L)
                .fileMd5("58e6a45a629910c6ff99145a688971ac")
                .fileSha1("ebd193463d3915d7e22219f52740056dfd26cbfe")
                .fileSha256("a903393463d3915d7e22219f52740056dfd26cbfeff321b")
                .pipelines(List.of(CommonCatalogFixtures.packagePipeline()))
                .build();
    }

    public static GitLabProjectPackagesAuthorizeGenericByPathPayload projectPackagesAuthorizeGenericByPathPayload() {
        return GitLabProjectPackagesAuthorizeGenericByPathPayloadBuilder.builder()
                .status(GitLabProjectPackagesAuthorizeGenericByPathStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectPackagesAuthorizeGenericPayload projectPackagesAuthorizeGenericPayload() {
        return GitLabProjectPackagesAuthorizeGenericPayloadBuilder.builder()
                .status(GitLabProjectPackagesAuthorizeGenericStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectPackagesCallGenericByPathFilter projectPackagesCallGenericByPathFilter() {
        return GitLabProjectPackagesCallGenericByPathFilterBuilder.builder()
                .downloadMode(GitLabProjectPackagesCallGenericByPathDownloadMode.PROXY)
                .build();
    }

    public static GitLabProjectPackagesCallGenericFilter projectPackagesCallGenericFilter() {
        return GitLabProjectPackagesCallGenericFilterBuilder.builder()
                .downloadMode(GitLabProjectPackagesCallGenericDownloadMode.PROXY)
                .build();
    }

    public static GitLabProjectPackagesGetPackageFilesDownloadFilter projectPackagesGetPackageFilesDownloadFilter() {
        return GitLabProjectPackagesGetPackageFilesDownloadFilterBuilder.builder()
                .downloadMode(GitLabProjectPackagesGetPackageFilesDownloadMode.PROXY)
                .build();
    }

    public static GitLabProjectPackagesListFilter projectPackagesListFilter() {
        return GitLabProjectPackagesListFilterBuilder.builder()
                .orderBy(GitLabProjectPackagesListOrderBy.CREATED_AT)
                .sort(GitLabProjectPackagesListSort.ASC)
                .packageType(GitLabPackageType.MAVEN)
                .packageName("package_name")
                .packageVersion("package_version")
                .includeVersionless(true)
                .status(GitLabProjectPackagesListStatus.DEFAULT)
                .build();
    }

    public static GitLabProjectPackagesListPackageFilesFilter projectPackagesListPackageFilesFilter() {
        return GitLabProjectPackagesListPackageFilesFilterBuilder.builder()
                .orderBy(GitLabProjectPackagesListPackageFilesOrderBy.ID)
                .sort(GitLabProjectPackagesListPackageFilesSort.ASC)
                .build();
    }

    public static GitLabProjectPackagesListPipelinesFilter projectPackagesListPipelinesFilter() {
        return GitLabProjectPackagesListPipelinesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }
}
