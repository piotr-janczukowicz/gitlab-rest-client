package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import java.time.Instant;
import java.util.List;

public final class ProjectImportExportCatalogFixtures {

    private ProjectImportExportCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectExportStatus projectExportStatus() {
        return GitLabProjectExportStatusBuilder.builder()
                .id(3_000_000_000L)
                .description("desc")
                .name("project1")
                .nameWithNamespace("John Doe / project1")
                .path("project1")
                .pathWithNamespace("namespace1/project1")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .exportStatus(GitLabProjectExportStatusExportStatus.QUEUED)
                .links(projectExportStatusLinks())
                .build();
    }

    public static GitLabProjectExportStatusLinks projectExportStatusLinks() {
        return GitLabProjectExportStatusLinksBuilder.builder()
                .apiUrl("https://gitlab.example.com/api/v4/projects/1/export/download")
                .webUrl("https://gitlab.example.com/gitlab-org/gitlab-test/download_export")
                .build();
    }

    public static GitLabProjectImportExportCreateProjectPayload projectImportExportCreateProjectPayload() {
        return GitLabProjectImportExportCreateProjectPayloadBuilder.builder()
                .description("description")
                .upload(projectImportExportCreateProjectUpload())
                .excludedRelations(List.of("excluded_relation"))
                .build();
    }

    public static GitLabProjectImportExportCreateProjectUpload projectImportExportCreateProjectUpload() {
        return GitLabProjectImportExportCreateProjectUploadBuilder.builder()
                .url("url")
                .httpMethod(GitLabProjectImportExportCreateProjectUploadHttpMethod.PUT)
                .build();
    }

    public static GitLabProjectImportExportGitPayload projectImportExportGitPayload() {
        return GitLabProjectImportExportGitPayloadBuilder.builder()
                .importUrl("import_url")
                .importUrlUser("import_url_user")
                .importUrlPassword("import_url_password")
                .build();
    }

    public static GitLabProjectImportExportRestoreGithubSyncPayload projectImportExportRestoreGithubSyncPayload() {
        return GitLabProjectImportExportRestoreGithubSyncPayloadBuilder.builder()
                .personalAccessToken("personal_access_token")
                .build();
    }
}
