package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

public final class EpicLinksCatalogFixtures {

    private EpicLinksCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupEpicLinksCreatePayload groupEpicLinksCreatePayload() {
        return GitLabGroupEpicLinksCreatePayloadBuilder.builder()
                .title("Epic title")
                .confidential(true)
                .build();
    }

    public static GitLabGroupEpicLinksUpdatePayload groupEpicLinksUpdatePayload() {
        return GitLabGroupEpicLinksUpdatePayloadBuilder.builder()
                .moveBeforeId(3_000_000_000L)
                .moveAfterId(3_000_000_000L)
                .build();
    }

    public static GitLabLinkedEpic linkedEpic() {
        return GitLabLinkedEpicBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .title("Linked epic")
                .groupId(3_000_000_000L)
                .parentId(3_000_000_000L)
                .hasChildren(true)
                .hasIssues(true)
                .reference("&1")
                .url("https://gitlab.example.com/groups/gitlab-org/-/epics/1")
                .relationUrl("https://gitlab.example.com/groups/gitlab-org/-/epics/1/links/1")
                .build();
    }
}
