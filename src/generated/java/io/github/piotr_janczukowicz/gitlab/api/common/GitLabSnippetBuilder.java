package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabSnippetBuilder {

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

    private GitLabSnippetBuilder() {}

    public static GitLabSnippetBuilder builder() {
        return new GitLabSnippetBuilder();
    }

    public static GitLabSnippetBuilder builder(final GitLabSnippet from) {
        return new GitLabSnippetBuilder()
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

    public GitLabSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabSnippetBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabSnippetBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabSnippetBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabSnippetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabSnippetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabSnippetBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabSnippetBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabSnippetBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitLabSnippetBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabSnippetBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabSnippetBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabSnippetBuilder files(final List<Map<String, Object>> files) {
        this.files = files;
        return this;
    }

    public GitLabSnippetBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabSnippetBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabSnippetBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabSnippet build() {
        return new GitLabSnippet(id, title, description, visibility, author, createdAt, updatedAt, projectId, webUrl, rawUrl, sshUrlToRepo, httpUrlToRepo, fileName, files, imported, importedFrom, repositoryStorage);
    }
}
