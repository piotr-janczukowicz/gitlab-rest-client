package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class NotesCatalogFixtures {

    private NotesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupNotesCreateAwardEmojiPayload groupNotesCreateAwardEmojiPayload() {
        return GitLabGroupNotesCreateAwardEmojiPayloadBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabGroupNotesCreateDiscussionsNotesPayload groupNotesCreateDiscussionsNotesPayload() {
        return GitLabGroupNotesCreateDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupNotesCreateEpicsNotesPayload groupNotesCreateEpicsNotesPayload() {
        return GitLabGroupNotesCreateEpicsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabGroupNotesCreateWikiPagesNotePayload groupNotesCreateWikiPagesNotePayload() {
        return GitLabGroupNotesCreateWikiPagesNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabGroupNotesListEpicsNotesFilter groupNotesListEpicsNotesFilter() {
        return GitLabGroupNotesListEpicsNotesFilterBuilder.builder()
                .orderBy(GitLabGroupNotesListEpicsNotesOrderBy.CREATED_AT)
                .sort(GitLabGroupNotesListEpicsNotesSort.ASC)
                .activityFilter(GitLabGroupNotesListEpicsNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabGroupNotesListWikiPagesNotesFilter groupNotesListWikiPagesNotesFilter() {
        return GitLabGroupNotesListWikiPagesNotesFilterBuilder.builder()
                .orderBy(GitLabGroupNotesListWikiPagesNotesOrderBy.CREATED_AT)
                .sort(GitLabGroupNotesListWikiPagesNotesSort.ASC)
                .activityFilter(GitLabGroupNotesListWikiPagesNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabGroupNotesUpdateDiscussionsNotesPayload groupNotesUpdateDiscussionsNotesPayload() {
        return GitLabGroupNotesUpdateDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabGroupNotesUpdateEpicsNotesPayload groupNotesUpdateEpicsNotesPayload() {
        return GitLabGroupNotesUpdateEpicsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }

    public static GitLabGroupNotesUpdateWikiPagesNotePayload groupNotesUpdateWikiPagesNotePayload() {
        return GitLabGroupNotesUpdateWikiPagesNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }

    public static GitLabIssueNoteWithCommandSummary issueNoteWithCommandSummary() {
        return GitLabIssueNoteWithCommandSummaryBuilder.builder()
                .id(3_000_000_000L)
                .type("DiscussionNote")
                .body("Note body.")
                .author(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .system(true)
                .noteableId(3_000_000_000L)
                .noteableType("Issue")
                .projectId(3_000_000_000L)
                .commitId("7b09ce7e6f80347baf0316c8c94cdba9a0a7e91d")
                .position(Map.of("key", "value"))
                .resolvable(true)
                .resolved(true)
                .resolvedBy(CommonCatalogFixtures.userBasic())
                .resolvedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .suggestions(List.of(CommonCatalogFixtures.suggestion()))
                .confidential(true)
                .internal(true)
                .imported(true)
                .importedFrom("github")
                .noteableIid(3_000_000_000L)
                .commandsChanges(Map.of("key", "value"))
                .summary(List.of("summary"))
                .build();
    }

    public static GitLabProjectNotesCreateIssuesDiscussionsNotesPayload
            projectNotesCreateIssuesDiscussionsNotesPayload() {
        return GitLabProjectNotesCreateIssuesDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectNotesCreateIssuesNotesPayload projectNotesCreateIssuesNotesPayload() {
        return GitLabProjectNotesCreateIssuesNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabProjectNotesCreateRequestsDiscussionsNotesPayload
            projectNotesCreateRequestsDiscussionsNotesPayload() {
        return GitLabProjectNotesCreateRequestsDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectNotesCreateRequestsNotesPayload projectNotesCreateRequestsNotesPayload() {
        return GitLabProjectNotesCreateRequestsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabProjectNotesCreateSnippetsDiscussionsNotesPayload
            projectNotesCreateSnippetsDiscussionsNotesPayload() {
        return GitLabProjectNotesCreateSnippetsDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectNotesCreateSnippetsNotesPayload projectNotesCreateSnippetsNotesPayload() {
        return GitLabProjectNotesCreateSnippetsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabProjectNotesCreateWikiPagesNotePayload projectNotesCreateWikiPagesNotePayload() {
        return GitLabProjectNotesCreateWikiPagesNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabProjectNotesListIssuesNotesFilter projectNotesListIssuesNotesFilter() {
        return GitLabProjectNotesListIssuesNotesFilterBuilder.builder()
                .orderBy(GitLabProjectNotesListIssuesNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectNotesListIssuesNotesSort.ASC)
                .activityFilter(GitLabProjectNotesListIssuesNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabProjectNotesListRequestsNotesFilter projectNotesListRequestsNotesFilter() {
        return GitLabProjectNotesListRequestsNotesFilterBuilder.builder()
                .orderBy(GitLabProjectNotesListRequestsNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectNotesListRequestsNotesSort.ASC)
                .activityFilter(GitLabProjectNotesListRequestsNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabProjectNotesListSnippetsNotesFilter projectNotesListSnippetsNotesFilter() {
        return GitLabProjectNotesListSnippetsNotesFilterBuilder.builder()
                .orderBy(GitLabProjectNotesListSnippetsNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectNotesListSnippetsNotesSort.ASC)
                .activityFilter(GitLabProjectNotesListSnippetsNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabProjectNotesListWikiPagesNotesFilter projectNotesListWikiPagesNotesFilter() {
        return GitLabProjectNotesListWikiPagesNotesFilterBuilder.builder()
                .orderBy(GitLabProjectNotesListWikiPagesNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectNotesListWikiPagesNotesSort.ASC)
                .activityFilter(GitLabProjectNotesListWikiPagesNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabProjectNotesUpdateIssuesDiscussionsNotesPayload
            projectNotesUpdateIssuesDiscussionsNotesPayload() {
        return GitLabProjectNotesUpdateIssuesDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabProjectNotesUpdateIssuesNotesPayload projectNotesUpdateIssuesNotesPayload() {
        return GitLabProjectNotesUpdateIssuesNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }

    public static GitLabProjectNotesUpdateRequestsDiscussionsNotesPayload
            projectNotesUpdateRequestsDiscussionsNotesPayload() {
        return GitLabProjectNotesUpdateRequestsDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabProjectNotesUpdateRequestsNotesPayload projectNotesUpdateRequestsNotesPayload() {
        return GitLabProjectNotesUpdateRequestsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }

    public static GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayload
            projectNotesUpdateSnippetsDiscussionsNotesPayload() {
        return GitLabProjectNotesUpdateSnippetsDiscussionsNotesPayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabProjectNotesUpdateSnippetsNotesPayload projectNotesUpdateSnippetsNotesPayload() {
        return GitLabProjectNotesUpdateSnippetsNotesPayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }

    public static GitLabProjectNotesUpdateWikiPagesNotePayload projectNotesUpdateWikiPagesNotePayload() {
        return GitLabProjectNotesUpdateWikiPagesNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }
}
