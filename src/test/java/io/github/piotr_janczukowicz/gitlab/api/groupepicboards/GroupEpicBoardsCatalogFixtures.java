package io.github.piotr_janczukowicz.gitlab.api.groupepicboards;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.util.List;

public final class GroupEpicBoardsCatalogFixtures {

    private GroupEpicBoardsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabEpicBoard epicBoard() {
        return GitLabEpicBoardBuilder.builder()
                .id(3_000_000_000L)
                .name("Team Board")
                .hideBacklogList(true)
                .hideClosedList(true)
                .group(CommonCatalogFixtures.basicGroupDetails())
                .labels(List.of(CommonCatalogFixtures.labelBasic()))
                .lists(List.of(epicBoardsList()))
                .build();
    }

    public static GitLabEpicBoardsList epicBoardsList() {
        return GitLabEpicBoardsListBuilder.builder()
                .id(3_000_000_000L)
                .label(CommonCatalogFixtures.labelBasic())
                .position(1)
                .listType("backlog")
                .build();
    }

    public static GitLabEpicBoardsListDetails epicBoardsListDetails() {
        return GitLabEpicBoardsListDetailsBuilder.builder()
                .id(3_000_000_000L)
                .label(CommonCatalogFixtures.labelBasic())
                .position(1)
                .listType("backlog")
                .collapsed(true)
                .build();
    }
}
