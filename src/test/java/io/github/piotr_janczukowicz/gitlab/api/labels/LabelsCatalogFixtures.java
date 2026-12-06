package io.github.piotr_janczukowicz.gitlab.api.labels;

public final class LabelsCatalogFixtures {

    private LabelsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectLabel projectLabel() {
        return GitLabProjectLabelBuilder.builder()
                .id(3_000_000_000L)
                .name("bug")
                .description("Bug reported by user")
                .textColor("#FFFFFF")
                .descriptionHtml("<p>Bug reported by user</p>")
                .color("#FF0000")
                .archived(true)
                .openIssuesCount(1)
                .closedIssuesCount(1)
                .openMergeRequestsCount(1)
                .subscribed(true)
                .priority(1)
                .isProjectLabel(true)
                .build();
    }

    public static GitLabProjectLabelsCreatePayload projectLabelsCreatePayload() {
        return GitLabProjectLabelsCreatePayloadBuilder.builder()
                .name("name")
                .color("color")
                .description("description")
                .archived(true)
                .priority(1)
                .build();
    }

    public static GitLabProjectLabelsDeleteFilter projectLabelsDeleteFilter() {
        return GitLabProjectLabelsDeleteFilterBuilder.builder()
                .labelId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabProjectLabelsGetFilter projectLabelsGetFilter() {
        return GitLabProjectLabelsGetFilterBuilder.builder()
                .includeAncestorGroups(true)
                .build();
    }

    public static GitLabProjectLabelsListFilter projectLabelsListFilter() {
        return GitLabProjectLabelsListFilterBuilder.builder()
                .withCounts(true)
                .includeAncestorGroups(true)
                .search("search")
                .archived(true)
                .build();
    }

    public static GitLabProjectLabelsPromotePayload projectLabelsPromotePayload() {
        return GitLabProjectLabelsPromotePayloadBuilder.builder().name("name").build();
    }

    public static GitLabProjectLabelsUpdateByNamePayload projectLabelsUpdateByNamePayload() {
        return GitLabProjectLabelsUpdateByNamePayloadBuilder.builder()
                .newName("new_name")
                .build();
    }

    public static GitLabProjectLabelsUpdatePayload projectLabelsUpdatePayload() {
        return GitLabProjectLabelsUpdatePayloadBuilder.builder()
                .labelId(3_000_000_000L)
                .newName("new_name")
                .build();
    }
}
