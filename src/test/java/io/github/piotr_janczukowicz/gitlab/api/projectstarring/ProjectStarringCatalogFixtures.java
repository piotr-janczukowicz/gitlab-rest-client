package io.github.piotr_janczukowicz.gitlab.api.projectstarring;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class ProjectStarringCatalogFixtures {

    private ProjectStarringCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectStarringListFilter projectStarringListFilter() {
        return GitLabProjectStarringListFilterBuilder.builder().search("search").build();
    }

    public static GitLabUserStarsProject userStarsProject() {
        return GitLabUserStarsProjectBuilder.builder()
                .starredSince(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.userBasic())
                .build();
    }
}
