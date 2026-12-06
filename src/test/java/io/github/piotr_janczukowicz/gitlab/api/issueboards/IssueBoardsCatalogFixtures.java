package io.github.piotr_janczukowicz.gitlab.api.issueboards;

public final class IssueBoardsCatalogFixtures {

    private IssueBoardsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectIssueBoardsCreateListPayload projectIssueBoardsCreateListPayload() {
        return GitLabProjectIssueBoardsCreateListPayloadBuilder.builder()
                .labelId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectIssueBoardsCreatePayload projectIssueBoardsCreatePayload() {
        return GitLabProjectIssueBoardsCreatePayloadBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabProjectIssueBoardsUpdateListPayload projectIssueBoardsUpdateListPayload() {
        return GitLabProjectIssueBoardsUpdateListPayloadBuilder.builder()
                .position(1)
                .build();
    }

    public static GitLabProjectIssueBoardsUpdatePayload projectIssueBoardsUpdatePayload() {
        return GitLabProjectIssueBoardsUpdatePayloadBuilder.builder()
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
