package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAssociationDetailsBuilder {

    private Long id;
    private String webUrl;
    private String name;
    private Long parentId;
    private Long organizationId;
    private Integer accessLevels;
    private String visibility;

    private GitLabGroupAssociationDetailsBuilder() {}

    public static GitLabGroupAssociationDetailsBuilder builder() {
        return new GitLabGroupAssociationDetailsBuilder();
    }

    public static GitLabGroupAssociationDetailsBuilder builder(final GitLabGroupAssociationDetails from) {
        return new GitLabGroupAssociationDetailsBuilder()
                .id(from.id())
                .webUrl(from.webUrl())
                .name(from.name())
                .parentId(from.parentId())
                .organizationId(from.organizationId())
                .accessLevels(from.accessLevels())
                .visibility(from.visibility());
    }

    public GitLabGroupAssociationDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder accessLevels(final Integer accessLevels) {
        this.accessLevels = accessLevels;
        return this;
    }

    public GitLabGroupAssociationDetailsBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupAssociationDetails build() {
        return new GitLabGroupAssociationDetails(id, webUrl, name, parentId, organizationId, accessLevels, visibility);
    }
}
