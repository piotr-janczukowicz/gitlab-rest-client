package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesWorkItemReferenceBuilder {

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

    private GitLabWorkItemsFeaturesWorkItemReferenceBuilder() {}

    public static GitLabWorkItemsFeaturesWorkItemReferenceBuilder builder() {
        return new GitLabWorkItemsFeaturesWorkItemReferenceBuilder();
    }

    public static GitLabWorkItemsFeaturesWorkItemReferenceBuilder builder(final GitLabWorkItemsFeaturesWorkItemReference from) {
        return new GitLabWorkItemsFeaturesWorkItemReferenceBuilder()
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
                .webPath(from.webPath());
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder globalId(final String globalId) {
        this.globalId = globalId;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder titleHtml(final String titleHtml) {
        this.titleHtml = titleHtml;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder workItemType(final GitLabWorkItemsType workItemType) {
        this.workItemType = workItemType;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder reference(final String reference) {
        this.reference = reference;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReferenceBuilder webPath(final String webPath) {
        this.webPath = webPath;
        return this;
    }

    public GitLabWorkItemsFeaturesWorkItemReference build() {
        return new GitLabWorkItemsFeaturesWorkItemReference(id, globalId, iid, title, titleHtml, state, confidential, workItemType, reference, webUrl, webPath);
    }
}
