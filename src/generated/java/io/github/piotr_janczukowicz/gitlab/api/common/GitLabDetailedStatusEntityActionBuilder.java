package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDetailedStatusEntityActionBuilder {

    private String icon;
    private String title;
    private String path;
    private String method;
    private String buttonTitle;
    private String confirmationMessage;

    private GitLabDetailedStatusEntityActionBuilder() {}

    public static GitLabDetailedStatusEntityActionBuilder builder() {
        return new GitLabDetailedStatusEntityActionBuilder();
    }

    public static GitLabDetailedStatusEntityActionBuilder builder(final GitLabDetailedStatusEntityAction from) {
        return new GitLabDetailedStatusEntityActionBuilder()
                .icon(from.icon())
                .title(from.title())
                .path(from.path())
                .method(from.method())
                .buttonTitle(from.buttonTitle())
                .confirmationMessage(from.confirmationMessage());
    }

    public GitLabDetailedStatusEntityActionBuilder icon(final String icon) {
        this.icon = icon;
        return this;
    }

    public GitLabDetailedStatusEntityActionBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabDetailedStatusEntityActionBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabDetailedStatusEntityActionBuilder method(final String method) {
        this.method = method;
        return this;
    }

    public GitLabDetailedStatusEntityActionBuilder buttonTitle(final String buttonTitle) {
        this.buttonTitle = buttonTitle;
        return this;
    }

    public GitLabDetailedStatusEntityActionBuilder confirmationMessage(final String confirmationMessage) {
        this.confirmationMessage = confirmationMessage;
        return this;
    }

    public GitLabDetailedStatusEntityAction build() {
        return new GitLabDetailedStatusEntityAction(icon, title, path, method, buttonTitle, confirmationMessage);
    }
}
