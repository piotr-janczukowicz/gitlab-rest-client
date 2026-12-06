package io.github.piotr_janczukowicz.gitlab.api.groupissueboards;

public final class GroupIssueBoardsCatalogFixtures {

    private GroupIssueBoardsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupIssueBoardsCreateListPayload groupIssueBoardsCreateListPayload() {
        return GitLabGroupIssueBoardsCreateListPayloadBuilder.builder()
                .labelId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupIssueBoardsCreatePayload groupIssueBoardsCreatePayload() {
        return GitLabGroupIssueBoardsCreatePayloadBuilder.builder().name("name").build();
    }

    public static GitLabGroupIssueBoardsUpdateListPayload groupIssueBoardsUpdateListPayload() {
        return GitLabGroupIssueBoardsUpdateListPayloadBuilder.builder()
                .position(1)
                .build();
    }

    public static GitLabGroupIssueBoardsUpdatePayload groupIssueBoardsUpdatePayload() {
        return GitLabGroupIssueBoardsUpdatePayloadBuilder.builder()
                .name("name")
                .hideBacklogList(true)
                .hideClosedList(true)
                .assigneeId(3_000_000_000L)
                .milestoneId(3_000_000_000L)
                .labels("labels")
                .weight(1)
                .build();
    }
}
