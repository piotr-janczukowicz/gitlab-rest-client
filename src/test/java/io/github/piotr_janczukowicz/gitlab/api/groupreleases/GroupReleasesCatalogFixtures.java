package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

public final class GroupReleasesCatalogFixtures {

    private GroupReleasesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupReleasesListFilter groupReleasesListFilter() {
        return GitLabGroupReleasesListFilterBuilder.builder()
                .sort(GitLabGroupReleasesListSort.ASC)
                .simple(true)
                .build();
    }
}
