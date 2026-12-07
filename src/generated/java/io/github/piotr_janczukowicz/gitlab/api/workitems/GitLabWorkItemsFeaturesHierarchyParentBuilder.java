package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceBasic;

@Generated
public final class GitLabWorkItemsFeaturesHierarchyParentBuilder {

    private Long id;
    private String globalId;
    private Long iid;
    private String title;
    private String titleHtml;
    private String state;
    private Boolean confidential;
    private GitLabWorkItemsType workItemType;
    private String reference;
    private String webUrl;
    private String webPath;
    private GitLabNamespaceBasic namespace;

    private GitLabWorkItemsFeaturesHierarchyParentBuilder() {}

    public static GitLabWorkItemsFeaturesHierarchyParentBuilder builder() {
        return new GitLabWorkItemsFeaturesHierarchyParentBuilder();
    }

    public static GitLabWorkItemsFeaturesHierarchyParentBuilder builder(final GitLabWorkItemsFeaturesHierarchyParent from) {
        return new GitLabWorkItemsFeaturesHierarchyParentBuilder()
                .id(from.id())
                .globalId(from.globalId())
                .iid(from.iid())
                .title(from.title())
                .titleHtml(from.titleHtml())
                .state(from.state())
                .confidential(from.confidential())
                .workItemType(from.workItemType())
                .reference(from.reference())
                .webUrl(from.webUrl())
                .webPath(from.webPath())
                .namespace(from.namespace());
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder workItemType(final GitLabWorkItemsType workItemType) {
        this.workItemType = workItemType;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder webPath(final String webPath) {
        this.webPath = webPath;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParentBuilder namespace(final GitLabNamespaceBasic namespace) {
        this.namespace = namespace;
        return this;
    }

    public GitLabWorkItemsFeaturesHierarchyParent build() {
        return new GitLabWorkItemsFeaturesHierarchyParent(id, globalId, iid, title, titleHtml, state, confidential, workItemType, reference, webUrl, webPath, namespace);
    }
}
