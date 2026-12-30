package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabLinkedEpicBuilder {

    private Long id;
    private Long iid;
    private String title;
    private Long groupId;
    private Long parentId;
    private Boolean hasChildren;
    private Boolean hasIssues;
    private String reference;
    private String url;
    private String relationUrl;

    private GitLabLinkedEpicBuilder() {}

    public static GitLabLinkedEpicBuilder builder() {
        return new GitLabLinkedEpicBuilder();
    }

    public static GitLabLinkedEpicBuilder builder(final GitLabLinkedEpic from) {
        return new GitLabLinkedEpicBuilder()
                .id(from.id())
                .iid(from.iid())
                .title(from.title())
                .groupId(from.groupId())
                .parentId(from.parentId())
                .hasChildren(from.hasChildren())
                .hasIssues(from.hasIssues())
                .reference(from.reference())
                .url(from.url())
                .relationUrl(from.relationUrl());
    }

    public GitLabLinkedEpicBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabLinkedEpicBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabLinkedEpicBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabLinkedEpicBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabLinkedEpicBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabLinkedEpicBuilder hasChildren(final Boolean hasChildren) {
        this.hasChildren = hasChildren;
        return this;
    }

    public GitLabLinkedEpicBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitLabLinkedEpicBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabLinkedEpicBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabLinkedEpicBuilder relationUrl(final String relationUrl) {
        this.relationUrl = relationUrl;
        return this;
    }

    public GitLabLinkedEpic build() {
        return new GitLabLinkedEpic(id, iid, title, groupId, parentId, hasChildren, hasIssues, reference, url, relationUrl);
    }
}
