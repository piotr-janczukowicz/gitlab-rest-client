package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import java.util.List;

@Generated
public final class GitLabUserPathBuilder {

    private Long id;
    private String username;
    private String publicEmail;
    private String name;
    private String state;
    private Boolean locked;
    private String avatarUrl;
    private String avatarPath;
    private List<GitLabCustomAttribute> customAttributes;
    private String webUrl;
    private String statusTooltipHtml;
    private Boolean showStatus;
    private String availability;
    private String path;

    private GitLabUserPathBuilder() {}

    public static GitLabUserPathBuilder builder() {
        return new GitLabUserPathBuilder();
    }

    public static GitLabUserPathBuilder builder(final GitLabUserPath from) {
        return new GitLabUserPathBuilder()
                .id(from.id())
                .username(from.username())
                .publicEmail(from.publicEmail())
                .name(from.name())
                .state(from.state())
                .locked(from.locked())
                .avatarUrl(from.avatarUrl())
                .avatarPath(from.avatarPath())
                .customAttributes(from.customAttributes())
                .webUrl(from.webUrl())
                .statusTooltipHtml(from.statusTooltipHtml())
                .showStatus(from.showStatus())
                .availability(from.availability())
                .path(from.path());
    }

    public GitLabUserPathBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserPathBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserPathBuilder publicEmail(final String publicEmail) {
        this.publicEmail = publicEmail;
        return this;
    }

    public GitLabUserPathBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUserPathBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabUserPathBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabUserPathBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabUserPathBuilder avatarPath(final String avatarPath) {
        this.avatarPath = avatarPath;
        return this;
    }

    public GitLabUserPathBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserPathBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabUserPathBuilder statusTooltipHtml(final String statusTooltipHtml) {
        this.statusTooltipHtml = statusTooltipHtml;
        return this;
    }

    public GitLabUserPathBuilder showStatus(final Boolean showStatus) {
        this.showStatus = showStatus;
        return this;
    }

    public GitLabUserPathBuilder availability(final String availability) {
        this.availability = availability;
        return this;
    }

    public GitLabUserPathBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabUserPath build() {
        return new GitLabUserPath(id, username, publicEmail, name, state, locked, avatarUrl, avatarPath, customAttributes, webUrl, statusTooltipHtml, showStatus, availability, path);
    }
}
