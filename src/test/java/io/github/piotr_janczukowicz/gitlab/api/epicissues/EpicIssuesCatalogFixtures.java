package io.github.piotr_janczukowicz.gitlab.api.epicissues;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;

public final class EpicIssuesCatalogFixtures {

    private EpicIssuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabEpicIssueLink epicIssueLink() {
        return GitLabEpicIssueLinkBuilder.builder()
                .id(3_000_000_000L)
                .relativePosition(1)
                .epic(CommonCatalogFixtures.epic())
                .issue(CommonCatalogFixtures.issueBasic())
                .build();
    }

    public static GitLabGroupEpicIssuesUpdatePayload groupEpicIssuesUpdatePayload() {
        return GitLabGroupEpicIssuesUpdatePayloadBuilder.builder()
                .moveBeforeId(GitLabGroupEpicIssuesUpdateMoveBeforeId.of(2L))
                .moveAfterId(GitLabGroupEpicIssuesUpdateMoveAfterId.of(2L))
                .page(1)
                .perPage(1)
                .build();
    }
}
