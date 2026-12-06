package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabPersonalSnippetBuilder {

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

    private GitLabPersonalSnippetBuilder() {}

    public static GitLabPersonalSnippetBuilder builder() {
        return new GitLabPersonalSnippetBuilder();
    }

    public static GitLabPersonalSnippetBuilder builder(final GitLabPersonalSnippet from) {
        return new GitLabPersonalSnippetBuilder()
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

    public GitLabPersonalSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPersonalSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabPersonalSnippetBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPersonalSnippetBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabPersonalSnippetBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabPersonalSnippetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPersonalSnippetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabPersonalSnippetBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabPersonalSnippetBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabPersonalSnippetBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitLabPersonalSnippetBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabPersonalSnippetBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabPersonalSnippetBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabPersonalSnippetBuilder files(final List<Map<String, Object>> files) {
        this.files = files;
        return this;
    }

    public GitLabPersonalSnippetBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabPersonalSnippetBuilder importedFrom(final String importedFrom) {
        this.importedFrom = importedFrom;
        return this;
    }

    public GitLabPersonalSnippetBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabPersonalSnippet build() {
        return new GitLabPersonalSnippet(id, title, description, visibility, author, createdAt, updatedAt, projectId, webUrl, rawUrl, sshUrlToRepo, httpUrlToRepo, fileName, files, imported, importedFrom, repositoryStorage);
    }
}
