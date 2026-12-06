package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import java.time.Instant;

public final class ProjectVulnerabilitiesCatalogFixtures {

    private ProjectVulnerabilitiesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectVulnerabilitiesCreateNotePayload projectVulnerabilitiesCreateNotePayload() {
        return GitLabProjectVulnerabilitiesCreateNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestDiffHeadSha("merge_request_diff_head_sha")
                .build();
    }

    public static GitLabProjectVulnerabilitiesCreatePayload projectVulnerabilitiesCreatePayload() {
        return GitLabProjectVulnerabilitiesCreatePayloadBuilder.builder()
                .findingId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectVulnerabilitiesListNotesFilter projectVulnerabilitiesListNotesFilter() {
        return GitLabProjectVulnerabilitiesListNotesFilterBuilder.builder()
                .orderBy(GitLabProjectVulnerabilitiesListNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectVulnerabilitiesListNotesSort.ASC)
                .activityFilter(GitLabProjectVulnerabilitiesListNotesActivityFilter.ALL_NOTES)
                .build();
    }

    public static GitLabProjectVulnerabilitiesUpdateNotePayload projectVulnerabilitiesUpdateNotePayload() {
        return GitLabProjectVulnerabilitiesUpdateNotePayloadBuilder.builder()
                .body("body")
                .confidential(true)
                .build();
    }
}
