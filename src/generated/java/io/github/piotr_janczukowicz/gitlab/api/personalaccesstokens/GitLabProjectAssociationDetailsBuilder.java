package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;
import java.time.Instant;

@Generated
public final class GitLabProjectAssociationDetailsBuilder {

    private Long id;
    private String description;
    private String name;
    private String nameWithNamespace;
    private String path;
    private String pathWithNamespace;
    private Instant createdAt;
    private GitLabProjectAssociationDetailsAccessLevels accessLevels;
    private String visibility;
    private String webUrl;
    private GitLabNamespaceBasic namespace;

    private GitLabProjectAssociationDetailsBuilder() {}

    public static GitLabProjectAssociationDetailsBuilder builder() {
        return new GitLabProjectAssociationDetailsBuilder();
    }

    public static GitLabProjectAssociationDetailsBuilder builder(final GitLabProjectAssociationDetails from) {
        return new GitLabProjectAssociationDetailsBuilder()
                .id(from.id())
                .description(from.description())
                .name(from.name())
                .nameWithNamespace(from.nameWithNamespace())
                .path(from.path())
                .pathWithNamespace(from.pathWithNamespace())
                .createdAt(from.createdAt())
                .accessLevels(from.accessLevels())
                .visibility(from.visibility())
                .webUrl(from.webUrl())
                .namespace(from.namespace());
    }

    public GitLabProjectAssociationDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder nameWithNamespace(final String nameWithNamespace) {
        this.nameWithNamespace = nameWithNamespace;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder pathWithNamespace(final String pathWithNamespace) {
        this.pathWithNamespace = pathWithNamespace;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder accessLevels(final GitLabProjectAssociationDetailsAccessLevels accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabProjectAssociationDetailsBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabProjectAssociationDetails build() {
        return new GitLabProjectAssociationDetails(id, description, name, nameWithNamespace, path, pathWithNamespace, createdAt, accessLevels, visibility, webUrl, namespace);
    }
}
