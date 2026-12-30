package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class LinkedEpicsCatalogFixtures {

    private LinkedEpicsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupLinkedEpicsCreatePayload groupLinkedEpicsCreatePayload() {
        return GitLabGroupLinkedEpicsCreatePayloadBuilder.builder()
                .targetGroupId("1")
                .targetEpicIid(3_000_000_000L)
                .linkType(GitLabGroupLinkedEpicsCreateLinkType.RELATES_TO)
                .build();
    }

    public static GitLabRelatedEpic relatedEpic() {
        return GitLabRelatedEpicBuilder.builder()
                .id(3_000_000_000L)
                .workItemId(3_000_000_000L)
                .iid(3_000_000_000L)
                .color("#1068bf")
                .textColor("#1068bf")
                .groupId(3_000_000_000L)
                .parentId(3_000_000_000L)
                .parentIid(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .title("My Epic")
                .description("Epic description")
                .confidential(true)
                .author(CommonCatalogFixtures.userBasic())
                .startDate(LocalDate.parse("2026-01-01"))
                .startDateIsFixed(true)
                .startDateFixed(LocalDate.parse("2026-01-01"))
                .startDateFromInheritedSource(Instant.parse("2026-01-01T00:00:00Z"))
                .startDateFromMilestones(Instant.parse("2026-01-01T00:00:00Z"))
                .endDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .dueDateIsFixed(true)
                .dueDateFixed(LocalDate.parse("2026-01-01"))
                .dueDateFromInheritedSource(Instant.parse("2026-01-01T00:00:00Z"))
                .dueDateFromMilestones(Instant.parse("2026-01-01T00:00:00Z"))
                .state("opened")
                .webEditUrl("http://gitlab.example.com/groups/test/-/epics/4/edit")
                .webUrl("http://gitlab.example.com/groups/test/-/epics/4")
                .references(CommonCatalogFixtures.issuableReferences())
                .reference("&1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .labels(List.of("label"))
                .upvotes(1)
                .downvotes(1)
                .subscribed(true)
                .links(relatedEpicLinks())
                .relatedEpicLinkId(3_000_000_000L)
                .linkType("relates_to")
                .linkCreatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .linkUpdatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabRelatedEpicLinks relatedEpicLinks() {
        return GitLabRelatedEpicLinksBuilder.builder()
                .self("http://gitlab.example.com/api/v4/groups/7/epics/5")
                .epicIssues("http://gitlab.example.com/api/v4/groups/7/epics/5/issues")
                .group("http://gitlab.example.com/api/v4/groups/7")
                .parent("http://gitlab.example.com/api/v4/groups/7/epics/4")
                .build();
    }
}
