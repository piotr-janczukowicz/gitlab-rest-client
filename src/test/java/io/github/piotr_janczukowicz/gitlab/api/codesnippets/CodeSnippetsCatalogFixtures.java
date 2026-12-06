package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CodeSnippetsCatalogFixtures {

    private CodeSnippetsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCodeSnippetsCreateFile codeSnippetsCreateFile() {
        return GitLabCodeSnippetsCreateFileBuilder.builder()
                .filePath("file_path")
                .content("content")
                .build();
    }

    public static GitLabCodeSnippetsCreatePayload codeSnippetsCreatePayload() {
        return GitLabCodeSnippetsCreatePayloadBuilder.builder()
                .title("title")
                .description("description")
                .visibility(GitLabVisibility.PRIVATE)
                .files(List.of(codeSnippetsCreateFile()))
                .fileName("file_name")
                .build();
    }

    public static GitLabCodeSnippetsCreateRepositoryStorageMovePayload
            codeSnippetsCreateRepositoryStorageMovePayload() {
        return GitLabCodeSnippetsCreateRepositoryStorageMovePayloadBuilder.builder()
                .destinationStorageName("destination_storage_name")
                .build();
    }

    public static GitLabCodeSnippetsListAllFilter codeSnippetsListAllFilter() {
        return GitLabCodeSnippetsListAllFilterBuilder.builder()
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .build();
    }

    public static GitLabCodeSnippetsListFilter codeSnippetsListFilter() {
        return GitLabCodeSnippetsListFilterBuilder.builder()
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCodeSnippetsListPublicFilter codeSnippetsListPublicFilter() {
        return GitLabCodeSnippetsListPublicFilterBuilder.builder()
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCodeSnippetsUpdateFile codeSnippetsUpdateFile() {
        return GitLabCodeSnippetsUpdateFileBuilder.builder()
                .action(GitLabCodeSnippetsUpdateFileAction.CREATE)
                .content("content")
                .filePath("file_path")
                .previousPath("previous_path")
                .build();
    }

    public static GitLabCodeSnippetsUpdatePayload codeSnippetsUpdatePayload() {
        return GitLabCodeSnippetsUpdatePayloadBuilder.builder()
                .content("content")
                .build();
    }

    public static GitLabPersonalSnippet personalSnippet() {
        return GitLabPersonalSnippetBuilder.builder()
                .id(3_000_000_000L)
                .title("test")
                .description("Ruby test snippet")
                .visibility(GitLabVisibility.PRIVATE)
                .author(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .projectId(3_000_000_000L)
                .webUrl("http://example.com/example/example/snippets/1")
                .rawUrl("http://example.com/example/example/snippets/1/raw")
                .sshUrlToRepo("ssh://user@gitlab.example.com/snippets/65.git")
                .httpUrlToRepo("https://gitlab.example.com/snippets/65.git")
                .fileName("add.rb")
                .files(List.of(Map.of("key", "value")))
                .imported(true)
                .importedFrom("none")
                .repositoryStorage("default")
                .build();
    }
}
