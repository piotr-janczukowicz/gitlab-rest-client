package io.github.piotr_janczukowicz.gitlab.api.events;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.time.LocalDate;

public final class EventsCatalogFixtures {

    private EventsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabEvent event() {
        return GitLabEventBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .actionName("closed")
                .targetId(3_000_000_000L)
                .targetIid(3_000_000_000L)
                .targetType("Issue")
                .authorId(3_000_000_000L)
                .targetTitle("Public project search field")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .note(CommonCatalogFixtures.note())
                .author(CommonCatalogFixtures.userBasic())
                .wikiPage(CommonCatalogFixtures.wikiPageBasic())
                .imported(true)
                .importedFrom("none")
                .pushData(pushEventPayload())
                .authorUsername("root")
                .build();
    }

    public static GitLabInstanceEventsListEventsFilter instanceEventsListEventsFilter() {
        return GitLabInstanceEventsListEventsFilterBuilder.builder()
                .scope("scope")
                .action("action")
                .targetType(GitLabInstanceEventsListEventsTargetType.ISSUE)
                .before(LocalDate.parse("2026-01-01"))
                .after(LocalDate.parse("2026-01-01"))
                .sort(GitLabInstanceEventsListEventsSort.ASC)
                .build();
    }

    public static GitLabInstanceEventsListUsersEventsFilter instanceEventsListUsersEventsFilter() {
        return GitLabInstanceEventsListUsersEventsFilterBuilder.builder()
                .action("action")
                .targetType(GitLabInstanceEventsListUsersEventsTargetType.ISSUE)
                .before(LocalDate.parse("2026-01-01"))
                .after(LocalDate.parse("2026-01-01"))
                .sort(GitLabInstanceEventsListUsersEventsSort.ASC)
                .build();
    }

    public static GitLabProjectEventsListFilter projectEventsListFilter() {
        return GitLabProjectEventsListFilterBuilder.builder()
                .action("action")
                .targetType(GitLabProjectEventsListTargetType.ISSUE)
                .before(LocalDate.parse("2026-01-01"))
                .after(LocalDate.parse("2026-01-01"))
                .sort(GitLabProjectEventsListSort.ASC)
                .build();
    }

    public static GitLabPushEventPayload pushEventPayload() {
        return GitLabPushEventPayloadBuilder.builder()
                .commitCount(1)
                .action("pushed")
                .refType("branch")
                .commitFrom("50d4420237a9de7be1304607147aec22e4a14af7")
                .commitTo("c5feabde2d8cd023215af4d2ceeb7a64839fc428")
                .ref("master")
                .commitTitle("Add simple search to projects in public area")
                .refCount(1)
                .build();
    }
}
