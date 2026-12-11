package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import java.time.Instant;
import java.util.List;

public final class DataManagementCatalogFixtures {

    private DataManagementCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAdminModel adminModel() {
        return GitLabAdminModelBuilder.builder()
                .recordIdentifier(GitLabAdminModelRecordIdentifier.of("text"))
                .modelClass("Project")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .fileSize(3_000_000_000L)
                .links(List.of(adminModelLink()))
                .checksumInformation(adminModelChecksumInformation())
                .build();
    }

    public static GitLabAdminModelChecksumInformation adminModelChecksumInformation() {
        return GitLabAdminModelChecksumInformationBuilder.builder()
                .checksum("checksum")
                .lastChecksum(Instant.parse("2026-01-01T00:00:00Z"))
                .checksumState("checksum_state")
                .checksumRetryCount(1)
                .checksumRetryAt(Instant.parse("2026-01-01T00:00:00Z"))
                .checksumFailure("checksum_failure")
                .build();
    }

    public static GitLabAdminModelLink adminModelLink() {
        return GitLabAdminModelLinkBuilder.builder()
                .type("view_model")
                .text("View project")
                .link("https://gitlab.example.com/admin/projects/gitlab-org/gitlab")
                .build();
    }

    public static GitLabDataManagementChecksumPayload dataManagementChecksumPayload() {
        return GitLabDataManagementChecksumPayloadBuilder.builder()
                .identifiers(List.of("text"))
                .checksumState(GitLabDataManagementChecksumState.STARTED)
                .build();
    }

    public static GitLabDataManagementListFilter dataManagementListFilter() {
        return GitLabDataManagementListFilterBuilder.builder()
                .identifiers(List.of("text"))
                .checksumState(GitLabDataManagementListChecksumState.PENDING)
                .cursor("cursor")
                .sort(GitLabDataManagementListSort.ASC)
                .build();
    }
}
