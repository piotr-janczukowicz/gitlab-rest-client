package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

public final class ProjectStarringCatalogFixtures {

    private ProjectStarringCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectStarringListFilter projectStarringListFilter() {
        return GitLabProjectStarringListFilterBuilder.builder().search("search").build();
    }
}
