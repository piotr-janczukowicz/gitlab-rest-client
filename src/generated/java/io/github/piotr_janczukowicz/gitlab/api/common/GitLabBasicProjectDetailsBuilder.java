package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabBasicProjectDetailsBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private String defaultBranch;
    private List<String> tagList;
    private List<String> topics;
    private String sshUrlToRepo;
    private String httpUrlToRepo;
    private String webUrl;
    private String readmeUrl;
    private Integer forksCount;
    private String licenseUrl;
    private GitLabLicenseBasic license;
    private String avatarUrl;
    private Integer starCount;
    private Instant lastActivityAt;
    private GitLabVisibility visibility;
    private GitLabNamespaceBasic namespace;
    private List<GitLabCustomAttribute> customAttributes;
    private String repositoryStorage;

    private GitLabBasicProjectDetailsBuilder() {}

    public static GitLabBasicProjectDetailsBuilder builder() {
        return new GitLabBasicProjectDetailsBuilder();
    }

    public static GitLabBasicProjectDetailsBuilder builder(final GitLabBasicProjectDetails from) {
        return new GitLabBasicProjectDetailsBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .defaultBranch(from.defaultBranch())
                .tagList(from.tagList())
                .topics(from.topics())
                .sshUrlToRepo(from.sshUrlToRepo())
                .httpUrlToRepo(from.httpUrlToRepo())
                .webUrl(from.webUrl())
                .readmeUrl(from.readmeUrl())
                .forksCount(from.forksCount())
                .licenseUrl(from.licenseUrl())
                .license(from.license())
                .avatarUrl(from.avatarUrl())
                .starCount(from.starCount())
                .lastActivityAt(from.lastActivityAt())
                .visibility(from.visibility())
                .namespace(from.namespace())
                .customAttributes(from.customAttributes())
                .repositoryStorage(from.repositoryStorage());
    }

    public GitLabBasicProjectDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder sshUrlToRepo(final String sshUrlToRepo) {
        this.sshUrlToRepo = sshUrlToRepo;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder httpUrlToRepo(final String httpUrlToRepo) {
        this.httpUrlToRepo = httpUrlToRepo;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder readmeUrl(final String readmeUrl) {
        this.readmeUrl = readmeUrl;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder licenseUrl(final String licenseUrl) {
        this.licenseUrl = licenseUrl;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder license(final GitLabLicenseBasic license) {
        this.license = license;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder starCount(final Integer starCount) {
        this.starCount = starCount;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder lastActivityAt(final Instant lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabBasicProjectDetailsBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabBasicProjectDetails build() {
        return new GitLabBasicProjectDetails(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, defaultBranch, tagList, topics, sshUrlToRepo, httpUrlToRepo, webUrl, readmeUrl, forksCount, licenseUrl, license, avatarUrl, starCount, lastActivityAt, visibility, namespace, customAttributes, repositoryStorage);
    }
}
