package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

public final class GroupLabelsCatalogFixtures {

    private GroupLabelsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupLabelsCreatePayload groupLabelsCreatePayload() {
        return GitLabGroupLabelsCreatePayloadBuilder.builder()
                .name("name")
                .color("color")
                .description("description")
                .archived(true)
                .build();
    }

    public static GitLabGroupLabelsDeleteFilter groupLabelsDeleteFilter() {
        return GitLabGroupLabelsDeleteFilterBuilder.builder().name("name").build();
    }

    public static GitLabGroupLabelsGetFilter groupLabelsGetFilter() {
        return GitLabGroupLabelsGetFilterBuilder.builder()
                .includeAncestorGroups(true)
                .includeDescendantGroups(true)
                .onlyGroupLabels(true)
                .build();
    }

    public static GitLabGroupLabelsListFilter groupLabelsListFilter() {
        return GitLabGroupLabelsListFilterBuilder.builder()
                .withCounts(true)
                .includeAncestorGroups(true)
                .includeDescendantGroups(true)
                .onlyGroupLabels(true)
                .search("search")
                .archived(true)
                .build();
    }

    public static GitLabGroupLabelsUpdateByNamePayload groupLabelsUpdateByNamePayload() {
        return GitLabGroupLabelsUpdateByNamePayloadBuilder.builder()
                .newName("new_name")
                .build();
    }

    public static GitLabGroupLabelsUpdatePayload groupLabelsUpdatePayload() {
        return GitLabGroupLabelsUpdatePayloadBuilder.builder()
                .labelId(3_000_000_000L)
                .newName("new_name")
                .build();
    }
}
