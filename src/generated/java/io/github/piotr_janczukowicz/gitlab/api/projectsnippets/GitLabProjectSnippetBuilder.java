package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectSnippetBuilder {

    private Long id;
    private String title;
    private String description;
    private GitLabVisibility visibility;
    private GitLabUserBasic author;
    private Instant createdAt;
    private Instant updatedAt;
    private Long projectId;
    private String webUrl;
    private String rawUrl;
    private String sshUrlToRepo;
    private String httpUrlToRepo;
    private String fileName;
    private List<Map<String, Object>> files;
    private Boolean imported;
    private String importedFrom;
    private String repositoryStorage;

    private GitLabProjectSnippetBuilder() {}

    public static GitLabProjectSnippetBuilder builder() {
        return new GitLabProjectSnippetBuilder();
    }

    public static GitLabProjectSnippetBuilder builder(final GitLabProjectSnippet from) {
        return new GitLabProjectSnippetBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .visibility(from.visibility())
                .author(from.author())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .projectId(from.projectId())
                .webUrl(from.webUrl())
                .rawUrl(from.rawUrl())
                .sshUrlToRepo(from.sshUrlToRepo())
                .httpUrlToRepo(from.httpUrlToRepo())
                .fileName(from.fileName())
                .files(from.files())
                .imported(from.imported())
                .importedFrom(from.importedFrom())
                .repositoryStorage(from.repositoryStorage());
    }

    public GitLabProjectSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectSnippetBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSnippetBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectSnippetBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabProjectSnippetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectSnippetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabProjectSnippetBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectSnippetBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabProjectSnippetBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitLabProjectSnippetBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabProjectSnippetBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabProjectSnippetBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabProjectSnippetBuilder files(final List<Map<String, Object>> files) {
        this.files = files;
        return this;
    }

    public GitLabProjectSnippetBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabProjectSnippetBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabProjectSnippetBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectSnippet build() {
        return new GitLabProjectSnippet(id, title, description, visibility, author, createdAt, updatedAt, projectId, webUrl, rawUrl, sshUrlToRepo, httpUrlToRepo, fileName, files, imported, importedFrom, repositoryStorage);
    }
}
