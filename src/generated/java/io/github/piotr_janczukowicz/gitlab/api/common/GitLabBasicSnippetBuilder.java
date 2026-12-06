package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabBasicSnippetBuilder {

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

    private GitLabBasicSnippetBuilder() {}

    public static GitLabBasicSnippetBuilder builder() {
        return new GitLabBasicSnippetBuilder();
    }

    public static GitLabBasicSnippetBuilder builder(final GitLabBasicSnippet from) {
        return new GitLabBasicSnippetBuilder()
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
                .httpUrlToRepo(from.httpUrlToRepo());
    }

    public GitLabBasicSnippetBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBasicSnippetBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabBasicSnippetBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabBasicSnippetBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabBasicSnippetBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabBasicSnippetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBasicSnippetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabBasicSnippetBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabBasicSnippetBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabBasicSnippetBuilder rawUrl(final String rawUrl) {
        this.rawUrl = rawUrl;
        return this;
    }

    public GitLabBasicSnippetBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabBasicSnippetBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabBasicSnippet build() {
        return new GitLabBasicSnippet(id, title, description, visibility, author, createdAt, updatedAt, projectId, webUrl, rawUrl, sshUrlToRepo, httpUrlToRepo);
    }
}
