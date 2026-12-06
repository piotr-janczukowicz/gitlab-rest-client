package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class ProjectSnippetsCatalogFixtures {

    private ProjectSnippetsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectSnippet projectSnippet() {
        return GitLabProjectSnippetBuilder.builder()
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

    public static GitLabProjectSnippetsCreateFile projectSnippetsCreateFile() {
        return GitLabProjectSnippetsCreateFileBuilder.builder()
                .filePath("file_path")
                .content("content")
                .build();
    }

    public static GitLabProjectSnippetsCreatePayload projectSnippetsCreatePayload() {
        return GitLabProjectSnippetsCreatePayloadBuilder.builder()
                .title("title")
                .description("description")
                .visibility(GitLabVisibility.PRIVATE)
                .files(List.of(projectSnippetsCreateFile()))
                .fileName("file_name")
                .build();
    }

    public static GitLabProjectSnippetsUpdateFile projectSnippetsUpdateFile() {
        return GitLabProjectSnippetsUpdateFileBuilder.builder()
                .action(GitLabProjectSnippetsUpdateFileAction.CREATE)
                .content("content")
                .filePath("file_path")
                .previousPath("previous_path")
                .build();
    }

    public static GitLabProjectSnippetsUpdatePayload projectSnippetsUpdatePayload() {
        return GitLabProjectSnippetsUpdatePayloadBuilder.builder()
                .content("content")
                .build();
    }
}
